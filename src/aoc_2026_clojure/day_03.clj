(ns aoc-2026-clojure.day-03
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(defn parse-input [input]
  (set
   (for [[i line] (map-indexed vector (str/split-lines input))
         [j c] (map-indexed vector line)
         :when (= c \#)]
     [i j])))

(defn add [[a b] [c d]] [(+ a c) (+ b d)])
(defn sub [[a b] [c d]] [(- a c) (- b d)])
(defn rot [[di dj]] [dj (- di)])

(defn horizontal? [[di dj]] (and (zero? di) (pos? dj)))
(defn up-right? [[di dj]] (and (<= di 0) (pos? dj)))

(defn count-squares [edge? trees]
  (count (for [p trees
               q trees
               :let [d (sub q p)
                     r (add p (rot d))
                     s (add r d)]
               :when (and (edge? d) (trees r) (trees s))]
           p)))

(defn part-1 [input] (count-squares horizontal? (parse-input input)))
(defn part-2 [input] (count-squares up-right? (parse-input input)))

(def input (delay (str/trim (slurp (io/resource "03.txt")))))
