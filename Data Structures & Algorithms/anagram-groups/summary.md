
## `List<List<String>>` 의 결과 반환에 사용 데이터 구조
```java
 HashMap<String, List<String>> map = new HashMap<>(); //생성
```
```java
return map.values().stream().toList(); // List<List<String>> 반환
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


 
