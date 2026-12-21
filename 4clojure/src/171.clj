(defn m-internval [coll]
  (let [s (apply sorted-set coll)]
    (case (count s)
      0 []
      1 [[(first s) (first s)]]
      (partition 2 (reduce
                    (fn [acc val]
                      (if (= (- val (last acc)) 1)
                        (if (even? (count acc))
                          (conj (pop acc) val)
                          (conj acc val))
                        (if (even? (count acc))
                          (conj acc val val)
                          (conj acc val))))
                    [(first s)]
                    (rest s))))))

(= (m-internval [1 2 3]) [[1 3]])

(= (m-internval [10 9 8 1 2 3]) [[1 3] [8 10]])

(= (m-internval [1 1 1 1 1 1 1]) [[1 1]])

(= (m-internval []) [])

(= (m-internval [19 4 17 1 3 10 2 13 13 2 16 4 2 15 13 9 6 14 2 11])
   [[1 4] [6 6] [9 11] [13 17] [19 19]])
