(ns advent-of-code.aoc2026-test
  (:require
   [clojure.test :refer :all]
   [advent-of-code.aoc2026 :as aoc]
   [clojure.string :as string]))


(deftest day2-tests
  (is (= (aoc/day2 "obbvb") 16))
  (is (= (aoc/day2 "roygbv") 11))
  (is (= (aoc/day2 "vbgyor") 30))
  (is (= (aoc/day2 "vvvvvv") 35))
  (is (= (aoc/day2 (string/replace (slurp "src/advent_of_code/inputs/2026_02.txt") "\n" "")) 3544)))
