(ns aoc-2026-clojure.day-01
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(defn- parse [input]
  (map parse-long (str/split-lines input)))

(defn- product-of-top-3 [cmp numbers]
  (->> (frequencies numbers)
       (sort-by val cmp)
       (take 3)
       (map key)
       (apply *)))

(defn part-1 [input] (product-of-top-3 > (parse input)))
(defn part-2 [input] (product-of-top-3 < (parse input)))

(def input (delay (slurp (io/resource "01.txt"))))
