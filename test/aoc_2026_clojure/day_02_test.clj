(ns aoc-2026-clojure.day-02-test
  (:require
   [aoc-2026-clojure.day-02 :refer [part-1 part-2]]
   [clojure.test :refer [deftest is]]))

(deftest day-02-part-1
  (is (= 11 (part-1 "roygbv")))
  (is (= 30 (part-1 "vbgyor")))
  (is (= 35 (part-1 "vvvvvv"))))

(deftest day-02-part-2
  (is (= 33 (part-2 "vrvbvg")))
  (is (= 55 (part-2 "groovyyoyo")))
  (is (= 103 (part-2 "roygbvroygbvroygbv"))))
