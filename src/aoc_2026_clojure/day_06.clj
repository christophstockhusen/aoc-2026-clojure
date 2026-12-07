(ns aoc-2026-clojure.day-06
  (:require
   [clojure.java.io :as io]
   [clojure.set :as set]
   [clojure.string :as str]))

(defn parse-input [input]
  (let [edges (for [line (str/split-lines input)
                    :let [[s & ts] (map parse-long (re-seq #"\d+" line))]
                    t ts
                    edge [[s t] [t s]]]
                edge)]
    (update-vals (group-by first edges) #(set (map second %)))))

(defn untangle [graph]
  (let [corner (some (fn [[k v]] (when (= 2 (count v)) k)) graph)
        node-cnt (count graph)]
    (loop [diagonals [[corner] (vec (graph corner))]
           visited (set/union #{corner} (graph corner))]
      (if (= node-cnt (count visited))
        diagonals
        (let [diagonal (peek diagonals)
              front (set/difference (set (mapcat graph diagonal)) visited)
              recent-pairs (partition 2 1 diagonal)
              center (map (fn [[l r]] (first (set/intersection (graph l) (graph r) front))) recent-pairs)
              next-diagonal (vec (concat (set/difference (graph (first diagonal)) (set center) visited)
                                         center
                                         (set/difference (graph (last diagonal)) (set center) visited)))]
          (recur (conj diagonals next-diagonal) (into visited next-diagonal)))))))

(defn middle [v] (get v (quot (count v) 2)))

(defn part-1 [input] (middle (middle (untangle (parse-input input)))))

(defn coordinates [diagonals]
  (let [middle-idx (quot (count diagonals) 2)]
    (into {} (for [[d diagonal] (map-indexed vector diagonals)
                   :let [offset (max 0 (- d middle-idx))]
                   [p light] (map-indexed vector diagonal)]
               [light [(- d p offset) (+ p offset)]]))))

(def transformations
  [(fn [[i j]] [i j])
   (fn [[i j]] [j i])
   (fn [[i j]] [(- i) j])
   (fn [[i j]] [j (- i)])
   (fn [[i j]] [i (- j)])
   (fn [[i j]] [(- j) i])
   (fn [[i j]] [(- i) (- j)])
   (fn [[i j]] [(- j) (- i)])])

(defn add [a b] (mapv + a b))
(defn sub [a b] (mapv - a b))

(defn fits? [light-coordinates anchors transformation]
  (apply = (map (fn [[light target-coordinates]]
                  (sub (transformation (light-coordinates light)) target-coordinates))
                anchors)))

(defn part-2
  ([input] (part-2 input {1 [47 30], 2 [29 59], 3 [56 35]} 2026))
  ([input anchors target]
   (let [light-coordinates (coordinates (untangle (parse-input input)))
         transformation (first (filter (partial fits? light-coordinates anchors) transformations))
         [light target-coordinates] (first anchors)
         delta (sub target-coordinates (transformation (light-coordinates light)))]
     (add delta (transformation (light-coordinates target))))))

(def input (delay (str/trim (slurp (io/resource "06.txt")))))
