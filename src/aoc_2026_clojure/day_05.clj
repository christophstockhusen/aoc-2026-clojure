(ns aoc-2026-clojure.day-05
  (:require
   [clojure.java.io :as io]
   [clojure.set :as set]
   [clojure.string :as str]))

(defn parse-button [s]
  (condp re-matches s
    #"bksp"       (fn [v] (quot v 10))
    #"oct"        (fn [v] (parse-long (format "%o" v)))
    #"(\d)->(\d)" :>> (fn [[_ a b]] (fn [v] (parse-long (str/replace (str v) a b))))
    #"\*(\d)"     :>> (fn [[_ a]] (fn [v] (* v (parse-long a))))
    #"/(\d)"      :>> (fn [[_ a]] (fn [v] (quot v (parse-long a))))
    #"(\d)"       :>> (fn [[_ a]] (fn [v] (parse-long (str v a))))))

(defn parse-input [input]
  (map (comp parse-button second) (re-seq #"\[(.+?)\]" input)))

(defn reachable [buttons max-presses allowed?]
  (loop [seen #{0}, frontier #{0}, presses 0]
    (if (or (empty? frontier) (= presses max-presses))
      seen
      (let [next (set/difference (set (for [v frontier
                                            press buttons
                                            :let [v' (press v)]
                                            :when (allowed? v')]
                                        v'))
                                 seen)]
        (recur (into seen next) next (inc presses))))))

(defn part-1 [input] (reduce + (reachable (parse-input input) 3 any?)))
(defn part-2 [input] (reduce + (reachable (parse-input input) ##Inf #(<= % 9999))))

(def input (delay (str/trim (slurp (io/resource "05.txt")))))
