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

    def test_eval_rnp(self):
        self.assertEqual(n.evalRPN(["1","2","+","3","*","4","-"]), 5)
        self.assertEqual(n.evalRPN(["10","6","9","3","+","-11","*","/","*","17","+","5","+"]), 22)

    def test_daily_temperatures(self):
        self.assertEqual(n.dailyTemperatures([30,38,30,36,35,40,28]), [1,4,1,2,1,0,0])
        self.assertEqual(n.dailyTemperatures([22,21,20]), [0,0,0])

    def test_car_fleet(self):
        self.assertEqual(n.carFleet(target = 10, position = [1,4], speed = [3,2]), 1)
        self.assertEqual(n.carFleet(target = 10, position = [4,1,0,7], speed = [2,2,1,1]), 3)
        self.assertEqual(n.carFleet(target=12, position=[10,8,0,5,3], speed=[2,4,1,1,3]), 3)