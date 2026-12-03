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

(def waypoints "roygbv")
(def waypoints-length (count waypoints))
(defn get-distance [start-idx end-idx] (+ (if (< start-idx end-idx) 0 waypoints-length) (- end-idx start-idx)))

(defn rearrange [program]
  (let [program-hashtable (frequencies program)]
    (->> (for [w-ref (apply str (concat (take 1 waypoints) (reverse (rest waypoints))))
               :when (some? (some (set program) [w-ref]))
               :let [x (repeat (program-hashtable w-ref) w-ref)]]
           x) (apply concat) (apply str))))

(defn day2
  "https://adventofcode.com/2026/day/2"
  ([program rearrange?]
   (let [program-ref (if rearrange? (rearrange program) program)]
     (loop [position (first waypoints)
            target (first program-ref)
            targets-left (rest program-ref)
            res 0]
       (if (nil? target)
         res
         (let [start-idx (string/index-of waypoints position)
               end-idx (string/index-of waypoints target)
               distance (get-distance start-idx end-idx)]
           (recur target
                  (first targets-left)
                  (rest targets-left)
                  (+ res distance)))))))
  ([program] (day2 program false)))

(defn day3
  "https://adventofcode.com/2026/day/3"
  [input-map]
  ;tadaaa
  1)
