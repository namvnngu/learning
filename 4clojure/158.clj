(defn m-decurry [func]
  (fn [& args]
    (loop [f func
           a args]
      (if (zero? (count a))
        f
        (recur (f (first a)) (rest a))))))

(= 10 ((m-decurry (fn [a]
                    (fn [b]
                      (fn [c]
                        (fn [d]
                          (+ a b c d))))))
       1 2 3 4))

(= 24 ((m-decurry (fn [a]
                    (fn [b]
                      (fn [c]
                        (fn [d]
                          (* a b c d))))))
       1 2 3 4))

(= 25 ((m-decurry (fn [a]
                    (fn [b]
                      (* a b))))
       5 5))
