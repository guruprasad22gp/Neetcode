package Valid_Palindrome;

public class Solution2 {
	public static void main(String[] args) {
		String s = "Was it a car or a cat I saw?";
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.isPalindrome(s));
	}

	public boolean isPalindrome(String s) {
		int i = 0;
		int j = s.length() - 1;

		while (i < j) {
			while (i < j && !Character.isLetterOrDigit(s.charAt(i))) {
				i++;
			}

			while (j > i && !Character.isLetterOrDigit(s.charAt(j))) {
				j--;
			}

			if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
				return false;
			}
			i++;
			j--;
		}

		return true;
	}
}
