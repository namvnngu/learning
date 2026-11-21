(defn m-map-default [default coll]
  (reduce #(assoc %1 %2 default) {} coll))

(= (m-map-default 0 [:a :b :c]) {:a 0 :b 0 :c 0})

(= (m-map-default "x" [1 2 3]) {1 "x" 2 "x" 3 "x"})

(= (m-map-default [:a :b] [:foo :bar]) {:foo [:a :b] :bar [:a :b]})
