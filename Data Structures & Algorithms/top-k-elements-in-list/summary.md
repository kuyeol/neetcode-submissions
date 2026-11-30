## `HashMap` 사용 고유 요소에 대한 누적 카운트
- 기존과 신규에 대해 +1 증가
```java
map.merge(key,1,Integer::sum);
```

## `HashMap` 의 조건을 만족하는 상위 k개의 요소를 필터링 한 뒤 $\\left\\{ 키_k \\right\\}$ 반환

- 변환 구조
```java
// 배열과 리스트 공통 구조
Set<Map.Entry<Integer, Integer>> ent = map.entrySet();
Stream<Map.Entry<Integer, Integer>> entryStream = ent.stream()
                                                     .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                                                     .limit(2);

// Stream 호출 시 재사용 불가
// 배열 반환 : int[] array = entryStream.mapToInt(Map.Entry::getKey).toArray();
// 리스트 반환 : List<Integer> list = entryStream.map(Map.Entry::getKey).toList();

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


### 추가 메서드
```java
//특정 값에 대한 제거
var x =....;
map.values().removeIf(v->v==x);
map.values().removeIf(v -> Objects.equals(v, x));
```


> [!note]
> - `Map` 은  `Collection` 에 상속되지 않는 유일한 인터페이스 이고 키와 값 간의 연결, 즉 키가 고유한 항목을 저장 한다
> - 맵 항목은 `Map.Entry` 인터페이스에 의해 정의 되어 두 개의 맵 항목은 키와 값이 모두 같으면 동일하다
> - 맵 항목의 해시 코드는 키와 값의 해시 코드에 배타적인 OR 연산을 적용한 결과로 정의 된다
>
>   - a. `keySet()` : 키는 중복이 불가능하므로 `Set` 타입(즉, `Collection`)으로 반환됨.
>   - b. `values()` : 값은 중복이 가능하고 순서가 없으므로 `Collection` 타입으로 반환됨.
>   - c. `entrySet()` : 키가 고유하므로 키-값 쌍 또한 고유하여 `Set` 타입으로 반환됨.
>    
> ```java
> Set<K> keys = map.keySet();
> Collection<V> values = map.values();
> Set<Map.Entry<K, V>> en = map.entrySet();
> ```



