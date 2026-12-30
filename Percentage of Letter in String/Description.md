# 2278. Percentage of Letter in String

**Difficulty:** Easy  
**Topics:** String, Counting  

---

## Problem Description

Given a string `s` and a character `letter`, return *the percentage of characters in `s` that equal `letter` rounded down to the nearest whole percent*.

---

## Examples

### Example 1
**Input:** `s = "foobar"`, `letter = "o"`  
**Output:** `33`  
**Explanation:**  
The percentage of characters in `s` that equal the letter `'o'` is $\lfloor \frac{2}{6} \times 100\% \rfloor = 33\%$, so we return `33`.

### Example 2
**Input:** `s = "jjjj"`, `letter = "k"`  
**Output:** `0`  
**Explanation:**  
The percentage of characters in `s` that equal the letter `'k'` is $0\%$, so we return `0`.

---

## Constraints

* $1 \le \text{s}.\text{length} \le 100$
* `s` consists of lowercase English letters.
* `letter` is a lowercase English letter.
