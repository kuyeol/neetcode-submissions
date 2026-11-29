
## `List<List<String>>` 의 결과 반환에 사용 데이터 구조
```java
// 초기화
 HashMap<String, List<String>> map = new HashMap<>(); 
```
```java
// List<List<String>> 반환
a. return map.values().stream().toList(); 
b. return new ArrayList<>(map.values());
```

## 중복키와 신규키의 경우를 포함한 데이터 저장
```java
map.computeIfAbsent(key, k -> new ArrayList<>()).add(str[i]);
```

## `char[] c` 변환 정렬 후 다시 문자열 변환 

```java
a.  String.copyValueOf(c);
b.  new String(c);
c.  String.valueOf(c);
```


 
