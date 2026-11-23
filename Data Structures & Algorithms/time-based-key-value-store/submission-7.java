class TimeMap {
    private HashMap<String, TreeMap<Integer, String>> map;
    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        Map<Integer, String> kMap = map.computeIfAbsent(key, (k) -> new TreeMap<>());
        kMap.put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> kMap = map.get(key);
        if (kMap == null) {
            return "";
        }
        if (kMap.containsKey(timestamp)) {
            return kMap.get(timestamp);
        }
        if (kMap.lowerKey(timestamp) != null) {
            return kMap.get(kMap.lowerKey(timestamp));
        }
        return "";
    }
}
