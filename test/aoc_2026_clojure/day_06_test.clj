(ns aoc-2026-clojure.day-06-test
  (:require
   [aoc-2026-clojure.day-06 :refer [part-1 part-2]]
   [clojure.test :refer [deftest is]]))

(def example "7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3")

(deftest day-06-part-1
  (is (= 6 (part-1 example))))

(deftest day-06-part-2
  (is (= [12 22] (part-2 example {1 [11 20], 2 [10 22], 3 [12 20]} 7))))
