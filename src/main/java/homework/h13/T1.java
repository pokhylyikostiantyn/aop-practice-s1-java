package homework.h13;

// https://leetcode.com/problems/first-bad-version/description/
public class T1 extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}

class VersionControl {
    boolean isBadVersion(int version) {
        return false;
    }
}



