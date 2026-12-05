(ns aoc-2026-clojure.day-05-test
  (:require
   [aoc-2026-clojure.day-05 :refer [part-1 part-2]]
   [clojure.test :refer [deftest is]]))

(def example "[9] [*9] [/2] [1->9] [oct] [bksp]")

(deftest day-05-part-1
  (is (= 4268 (part-1 example))))

(deftest day-05-part-2
  (is (= 35332647 (part-2 example))))
