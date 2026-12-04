# 2133. Check if Every Row and Column Contains All Numbers

**Difficulty:** Easy  
**Topics:** Array, Hash Table, Matrix  

---

## Problem Description

An $n \times n$ matrix is valid if every row and every column contains all the integers from 1 to $n$ (inclusive).

Given an $n \times n$ integer matrix `matrix`, return *`true` if the matrix is valid. Otherwise, return `false`*.

---

## Examples

### Example 1

![example_1](https://assets.leetcode.com/uploads/2021/12/21/example1drawio.png)

**Input:** `matrix = [[1,2,3],[3,1,2],[2,3,1]]`  
**Output:** `true`  
**Explanation:** In this case, $n = 3$, and every row and column contains the numbers 1, 2, and 3.  
Hence, we return true.

### Example 2

![example_2](https://assets.leetcode.com/uploads/2021/12/21/example2drawio.png)

**Input:** `matrix = [[1,1,1],[1,2,3],[1,2,3]]`  
**Output:** `false`  
**Explanation:** In this case, $n = 3$, but the first row and the first column do not contain the numbers 2 or 3.  
Hence, we return false.

---

## Constraints

* $n == \text{matrix}.\text{length} == \text{matrix}[i].\text{length}$
* $1 \le n \le 100$
* $1 \le \text{matrix}[i][j] \le n$
