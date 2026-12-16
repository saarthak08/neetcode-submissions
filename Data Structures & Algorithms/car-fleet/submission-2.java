class Solution {
    class Car implements Comparable<Car> {
        int position;
        double time;
        int speed;

        public Car(int position, double time) {
            this.position = position;
            this.time = time;
        }
        
        public int compareTo(Car other) {
            return Integer.compare(other.position, this.position);
        }
    }

    public int carFleet(int target, int[] position, int[] speed) {
        Car[] cars = new Car[position.length];
        for (int i=0; i<position.length; i++) {
            int pos = position[i];
            int sp = speed[i];
            double time = (double)(target - pos) / sp;
            Car c = new Car(pos, time);
            cars[i] = c;
        }
        Arrays.sort(cars);
        Stack<Car> stack = new Stack<>();
        int result = 0;
        for(Car c: cars) {
            while(!stack.isEmpty() && stack.peek().time < c.time) {
                stack.pop();
            }
            if(stack.isEmpty()) {
                result++;
            } 
            stack.push(c);
        }     
        return result;
    }
}
