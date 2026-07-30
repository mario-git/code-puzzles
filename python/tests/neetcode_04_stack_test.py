from neetcode_04_stack import MinStack
import neetcode_04_stack as n
import unittest

class NeetCodeStackTest(unittest.TestCase):
    def test_is_valid(self):
        self.assertTrue(n.isValid("[]"))
        self.assertTrue(n.isValid("([{}])"))
        self.assertFalse(n.isValid("[(])"))

    def test_min_stack(self):
        minStack = MinStack()
        minStack.push(1)
        minStack.push(2)
        minStack.push(0)
        self.assertEqual(minStack.getMin(), 0)
        minStack.pop()
        self.assertEqual(minStack.top(), 2)
        self.assertEqual(minStack.getMin(), 1)