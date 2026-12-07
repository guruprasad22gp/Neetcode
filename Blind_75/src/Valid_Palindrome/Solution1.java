package Valid_Palindrome;

public class Solution1 {
	public static void main(String[] args) {
		String s = "Was it a car or a cat I saw?";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isPalindrome(s));
	}

	public boolean isPalindrome(String s) {
		int i = 0;
		int j = s.length() - 1;

		while (i < j) {
			while (i < j && !isAlphaNum(s.charAt(i))) {
				i++;
			}

			while (j > i && !isAlphaNum(s.charAt(j))) {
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

	private boolean isAlphaNum(char ch) {
		return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9');
	}
}
