(ns aoc-2026-clojure.day-04
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(defn printable? [colors length]
  (->> colors
       (group-by (fn [[k _]] (mod k length)))
       vals
       (every? (fn [group] (apply = (map second group))))))

(defn min-instructions [barcode]
  (let [colors (keep-indexed (fn [i c] (when (not= c \?) [i c])) barcode)]
    (first (filter #(printable? colors %) (range 1 (inc (count barcode)))))))

(defn part-1 [input] (reduce + (map min-instructions (str/split-lines input))))
(defn part-2 [input] (min-instructions (str/join (str/split-lines input))))

(def input (delay (str/trim (slurp (io/resource "04.txt")))))
