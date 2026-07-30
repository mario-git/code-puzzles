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

# https://neetcode.io/problems/minimum-stack
class MinStack:
    def __init__(self):
        self.stack = []
        self.min_stack = []

    def push(self, val: int) -> None:
        self.stack.append(val)
        if self.min_stack:
            self.min_stack.append(min(val, self.min_stack[-1]))
        else:
            self.min_stack.append(val)

    def pop(self) -> None:
        self.stack.pop()
        self.min_stack.pop()

    def top(self) -> int:
        return self.stack[-1]

    def getMin(self) -> int:
        return self.min_stack[-1]

# https://neetcode.io/problems/evaluate-reverse-polish-notation
def evalRPN(tokens: List[str]) -> int:
    stack = []
    operators = set(["+", "-", "*", "/"])
    for curr in tokens:
        if str.isdigit(curr.lstrip("-")):
            stack.append(curr)
            continue
        b = stack.pop()
        a = stack.pop()
        if not curr in operators: raise Exception("Nein!")
        res = eval(a + curr + b)
        stack.append(str(int(res)))
    return int(stack[0])

# another working solution, no "eval" but goes slower
def evalRPN_another(tokens: List[str]) -> int:
    stack = []
    ops = {
        "+": lambda a, b: a+b,
        "-": lambda a, b: a-b,
        "*": lambda a, b: a*b,
        "/": lambda a, b: int(a / b),
    }
    for curr in tokens:
        if str.isdigit(curr.lstrip("-")):
            stack.append(int(curr))
            continue
        b = stack.pop()
        a = stack.pop()
        stack.append(ops[curr](a, b))
    return stack[0]