from typing import List

# https://neetcode.io/problems/validate-parentheses
def isValid(s: str) -> bool:
    parens = {")": "(", "]": "[", "}": "{"}
    p_vals = parens.values()
    stack = []
    for c in s:
        if c in p_vals or stack == []:
            stack.append(c)
            continue

        if stack[-1] == parens[c]:
            stack.pop()
        else:
            return False

    return stack == []