(ns aoc-2026-clojure.core
  (:require
   [aoc-2026-clojure.day-01 :as day-01]))

(defn -main [& _args]
  (println "Day 01 - Part 1:" (day-01/part-1 @day-01/input))
  (println "Day 01 - Part 2:" (day-01/part-2 @day-01/input))
  )
