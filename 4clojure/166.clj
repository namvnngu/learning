(defn m-comp-key [comp x y]
  (let [v1 (comp x y)
        v2 (comp y x)]
    (cond
      (= v1 v2) :eq
      (and (false? v1) (true? v2)) :gt
      (and (true? v1) (false? v2)) :lt
      :else false)))

(= :gt (m-comp-key < 5 1))

(= :eq (m-comp-key (fn [x y] (< (count x) (count y))) "pear" "plum"))

(= :lt (m-comp-key (fn [x y] (< (mod x 5) (mod y 5))) 21 3))

(= :gt (m-comp-key > 0 2))
