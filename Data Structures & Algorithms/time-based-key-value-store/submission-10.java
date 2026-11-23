class TimeMap {
    class Pair<T, R> {
        public T v1;
        public R v2;
        public Pair(T v1, R v2) {
            this.v1 = v1;
            this.v2 = v2;
        }
    }

    private HashMap<String, List<Pair<Integer, String>>> map;
    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        List<Pair<Integer, String>> list = map.computeIfAbsent(key, (k) -> new ArrayList<>());
        list.add(new Pair(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Pair<Integer, String>> list = map.get(key);
        if (list == null) {
            return "";
        }
        int l = 0;
        int r = list.size() - 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (list.get(m).v1 == timestamp) {
                return list.get(m).v2;
            }
            if (timestamp < list.get(m).v1) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return r >= 0 ? list.get(r).v2 : "";
    }
}
