(ns advent-of-code.aoc2026-test
  (:require
   [clojure.test :refer :all]
   [advent-of-code.aoc2026 :as aoc]
   [clojure.string :as string]))


(deftest day2-tests
  (testing "rearrange"
    (is (= (aoc/rearrange "rybryb") "rrbbyy"))
    (is (= (aoc/rearrange "vrvbvg") "rvvvbg")))
  (testing "whole program - part 1"
    (is (= (aoc/day2 "obbvb") 16))
    (is (= (aoc/day2 "roygbv") 11))
    (is (= (aoc/day2 "vbgyor") 30))
    (is (= (aoc/day2 "vvvvvv") 35))
    (is (= (aoc/day2 (string/replace (slurp "src/advent_of_code/inputs/2026_02.txt") "\n" "")) 3544)))
  (testing "whole program - part 2"
    (is (= (aoc/day2 "rybryb" true) 32))
    (is (= (aoc/day2 "vrvbvg" true) 33))
    (is (= (aoc/day2 "groovyyoyo" true) 55))
    (is (= (aoc/day2 "roygbvroygbvroygbv" true) 103))
    (is (= (aoc/day2 (string/replace (slurp "src/advent_of_code/inputs/2026_02.txt") "\n" "") true) 5683))))

(deftest day3-tests
  (are [input-map expected]
      (= (aoc/day3 input-map) expected)
    "#...#
.....
.....
.....
#...#" 1
;;    ".#..#
;; .....
;; .....
;; .#..#
;; ....." 1
;;    ".....
;; .....
;; .##..
;; .##..
;; ....." 1
;;    "#.###
;; .##.#
;; ##.##
;; .#.#.
;; .##.#" 1
;;    "#..#
;; .##.
;; .##.
;; #..#" 2
;;    "#...#
;; .....
;; ..#.#
;; .....
;; #.#.#" 2
;;    "#...#..
;; .......
;; ..#...#
;; .......
;; #...#..
;; .......
;; ..#...#" 2
;;    ".##..
;; .##.#
;; .....
;; #.##.
;; ..##." 2
;;    "#.#.#
;; .....
;; #.#.#
;; .....
;; #.#.#" 5
;;    "#####
;; #####
;; #####
;; #####
;; #####" 30
;;    (slurp "src/advent_of_code/inputs/2026_03.txt") -1 ;tbd
                 ))
