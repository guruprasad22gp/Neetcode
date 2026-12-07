package Valid_Palindrome;

public class Solution3 {
	public static void main(String[] args) {
		String s = "Was it a car or a cat I saw?";
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.isPalindrome(s));
	}

	public boolean isPalindrome(String s) {
		StringBuilder sb = new StringBuilder();
		for (char ch : s.toCharArray()) {
			if (Character.isLetterOrDigit(ch)) {
				sb.append(Character.toLowerCase(ch));
			}
		}

		return sb.toString().equals(sb.reverse().toString());
	}
}