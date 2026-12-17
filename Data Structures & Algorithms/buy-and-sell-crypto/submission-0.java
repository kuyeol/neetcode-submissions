
// # Two Pointer
// - `변수` : 사는날 , 파는날 , 최대이익 초기화
// - `while` : 파는날 갱신 하며 배열 길이 까지 순회
//  - 사는 가격과 파는 가격을 비교 
//  - caseA: 사는 가격보다 파는 가격이 크다면 차액을 현재 최대이익과 비교해 갱신
//  - caseB: 가격이동일하거나 사는가격이 비싸다면 사는날을 현재 인덱스(파는날)로 할당
//  - 파는날 인덱스 증가
// - `return` : 최대 이익 반환



class Solution {
    public int maxProfit(int[] P) {
        int days = P.length;
        int buyDay = 0;
        int sellDay = 1;
        int maxGain = 0;
        while (sellDay < days) {
            int diff = P[sellDay] - P[buyDay];
            if (0 < diff) {
                maxGain = Math.max(maxGain, diff);
            } else {
                buyDay=sellDay;
            }
            sellDay++;
        }

        return maxGain;
    }
}