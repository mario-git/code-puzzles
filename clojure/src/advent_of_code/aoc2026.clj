(ns advent-of-code.aoc2026
  (:require [clojure.string :as string]))


(defn day1
  "https://adventofcode.com/2026/day/1"
  [file take-last?]
  (->> (slurp file)
       (#(string/split % #"\n"))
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


(defn day2
  "https://adventofcode.com/2026/day/2"
  [program]
  (let [waypoints-ref "roygbv"
        waypoints-ref-length (count waypoints-ref)]
    (loop [position (first waypoints-ref)
           target (first program)
           targets-left (rest program)
           res 0]
      (if (nil? target)
        res
        (let [start-idx (string/index-of waypoints-ref position)
              end-idx (string/index-of waypoints-ref target)
              distance (+ (if (< start-idx end-idx) 0 waypoints-ref-length) (- end-idx start-idx))]
          (recur target
                 (first targets-left)
                 (rest targets-left)
                 (+ res distance)))))))

(comment
  ;part 1
  (day2 (string/replace  (slurp "src/advent_of_code/inputs/2026_02.txt") "\n" ""))
  ;3544

  ;part 2
  ;...
  )
