(ns advent-of-code.aoc2026
  (:require [clojure.string :as str]))


(defn day1
  "https://adventofcode.com/2026/day/1"
  [file take-last?]
  (->> (slurp file)
       (#(str/split % #"\n"))
       (map (fn [s] (Integer/parseInt s)))
       frequencies
       (sort-by second)
       ((if take-last? take-last take) 3)
       (map first)
       (apply *)))

(comment
   ;part 1
   (day1 "src/advent_of_code/inputs/2026_01.txt" true)
   ;71020800

   ;part 2
   (day1 "src/advent_of_code/inputs/2026_01.txt" false)
   ;31507434
  )
