import neetcode_03_stack as n
import unittest

class NeetCodeStackTest(unittest.TestCase):
    def test_is_valid(self):
        self.assertTrue(n.isValid("[]"))
        self.assertTrue(n.isValid("([{}])"))
        self.assertFalse(n.isValid("[(])"))