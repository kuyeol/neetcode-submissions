## `HashMap` 사용 고유 요소에 대한 누적 카운트
- 기존과 신규에 대해 +1 증가
```java
map.merge(key,1,Integer::sum);
```

## HashMap 의 요소의 조건에 대해 필터링 한 뒤 키를 반환
```java
int[] array =  map.entrySet().stream()
                  .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                  .limit(2)
                  .mapToInt(Map.Entry::getKey).toArray();
```

```java
int[] array =  map.entrySet().stream()
                  .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                  .limit(2)
                  .mapToInt(Map.Entry::getKey).toArray();
```
