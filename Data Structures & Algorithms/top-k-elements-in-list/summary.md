## `HashMap` 사용 고유 요소에 대한 누적 카운트
- 기존과 신규에 대해 +1 증가
```java
map.merge(key,1,Integer::sum);
```

## `HashMap` 의 조건을 만족하는 상위 k개의 요소를 필터링 한 뒤 $\\left\\{ 키_k \\right\\}$ 반환

- 분할 변환 구조
```java
Set<String> keySet = map.keySet();
List<String> keyList = new ArrayList<>(keySet);
keyList.sort(Comparator.reverseOrder());
```

- 배열
```java
int topK = ...;
int[] array =  map.entrySet().stream()
                  .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                  .limit(topK)
                  .mapToInt(Map.Entry::getKey).toArray();
```

- 리스트
```java
int topK = ...;
List<Integer> list = map.entrySet().stream()
                        .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                        .limit(topK)
                        .map(Map.Entry::getKey)
                        .toList();
```



> [!note]
> `HashMap` 은  Collection 에서 상속되지 않는 유일한 인터페이스
>  - keySet(): 키는 중복이 불가능하므로 Set 타입(즉, Collection)으로 반환됨.
>  - values(): 값은 중복이 가능하고 순서가 없으므로 Collection 타입으로 반환됨.
>  - entrySet(): 키가 고유하므로 키-값 쌍 또한 고유하여 Set 타입으로 반환됨.
>  - 
> ```java
> Set<K> keys = map.keySet();
> Collection<V> values = map.values();
> ```

