# Longest Valid Parentheses

Java solution for finding the length of the longest valid (well-formed) parentheses substring in a given string containing only `'('` and `')'`.

## Problem Description

Given a string `s` consisting solely of `'('` and `')'`, return the length of the longest contiguous substring of balanced parentheses.

### Examples

- **Input:** `s = "(()"`  
  **Output:** `2`  
  **Explanation:** The longest valid parentheses substring is `"()"`.

- **Input:** `s = ")()())"`  
  **Output:** `4`  
  **Explanation:** The longest valid parentheses substring is `"()()"`.

- **Input:** `s = ""`  
  **Output:** `0`

### Constraints
- `0 <= s.length <= 3 * 10^4`
- `s[i]` is either `'('` or `')'`

---

## Approach

The solution uses an index-based `Stack` to track unmatched parentheses in a single pass:

1. Return `0` immediately if the string is `null` or shorter than 2 characters.
2. Push `-1` onto `indexStack` as an initial base index for length calculation.
3. Iterate through each character of the string:
   - If the character is `'('`, push its index onto the stack.
   - If the character is `')'`, pop the top element:
     - If the stack becomes empty, push the current index as the new base boundary.
     - Otherwise, compute `i - indexStack.peek()` and update `maxLen`.

### Complexity Analysis
- **Time Complexity:** `O(n)` — Each index in the string is pushed and popped at most once.
- **Space Complexity:** `O(n)` — In the worst case (all `'('`), the stack stores up to `n` indices.

---

## How to Run

1. Compile the Java file:
   ```bash
   javac LongestValidParentheses.java
