(ns aoc-2026-clojure.day-02
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(def waypoints "roygbv")
(def n (count waypoints))
(def index (zipmap waypoints (range)))

(defn dist [a b]
  (let [steps (mod (- (index b) (index a)) n)]
    (if (zero? steps) n steps)))

(defn total-distance [program]
  (reduce + (map dist (cons \r program) program)))

(def longest-order (zipmap "rvbgyo" (range)))

(defn part-1 [input] (total-distance input))
(defn part-2 [input] (total-distance (sort-by longest-order input)))

(def input (delay (str/trim (slurp (io/resource "02.txt")))))
