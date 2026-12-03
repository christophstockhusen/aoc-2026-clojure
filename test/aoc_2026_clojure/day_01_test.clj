(ns aoc-2026-clojure.day-01-test
  (:require
   [aoc-2026-clojure.day-01 :refer [part-1 part-2]]
   [clojure.test :refer [deftest is]]))

(def input "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(deftest part-1-test
  (is (= 186276 (part-1 input))))

(deftest part-2-test
  (is (= 193050 (part-2 input))))
