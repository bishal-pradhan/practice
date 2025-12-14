//"Instagram restricts who can view stories depending on user relationships
//and privacy settings.
//You are required to design a method that checks if a user can view another
//user's story based on the following conditions:
//
//The user must be following the person.
//If the account is private, the viewer must be a close friend to see the story.
//
//Task:
//Create a class InstagramUser with three boolean variables:
//isFollowing, isPrivateAccount, and isCloseFriend.
//Define a method canViewStory() that returns:
//""Can view"" if the user is following and either the account is not
//private or they are a close friend.
//""Cannot view"" otherwise."
//==============================================
//"Design Friend Suggestion System Module.
//Instagram suggests friends based on mutual connections and account
//verification status. Verified users are prioritized for suggestions.
//
//Task:
//Create a class User with:
//int mutualFriends
//boolean isVerified
//Write a method getSuggestionLevel() that returns:
//- ""Strong Suggestion"" if mutualFriends ≥ 10 and the user is verified.
//- ""Moderate Suggestion"" if mutualFriends is between 1 and 9.
//- ""Low Suggestion"" if mutualFriends = 0 or the user is not verified."

package pratice.nit.example;
import java.util.Scanner;


public class InstragramUser {
	boolean isFollowing;
	boolean isPrivateAccount;
	boolean isCloseFriend;
	int mutualFriendsYear;
	boolean mutualFriends;
	void canViewAccount(boolean isFollowing,boolean isCloseFriend,boolean  isPrivateAccount ) {
		this.isCloseFriend=isCloseFriend;
		this.isFollowing=isFollowing;
		this.isPrivateAccount=isPrivateAccount;
		if(this.isCloseFriend && (this.isFollowing && this.isPrivateAccount)) {
			System.out.println("Can view the profile ");
		}else {
			System.out.println("Cannot view the Profile");
		}
	}
	void getSuggestionLevel(boolean mutualFriends, int mutualFriendsYear) {
		this.mutualFriendsYear=mutualFriendsYear;
		this.mutualFriends=mutualFriends;
		
		if(this.mutualFriends==true) {
			if(this.mutualFriendsYear==0) {
				System.out.println("Low Suggestion");
				
			}else if(this.mutualFriendsYear>0 && this.mutualFriendsYear<10) {
				System.out.println("Moderate Suggestion");
			}else {
				System.out.println("Strong Suggestion");
			}
		}else {
			System.out.println("Your not Mutual Friend");
		}
	}
	

	public static void main(String[] args) {
		InstragramUser i= new InstragramUser();
		Scanner sc= new Scanner(System.in);
		System.out.println("your Following (Write true or false) : ");
		boolean isFollowing=sc.nextBoolean();
		System.out.println("user Account is Private (Write true or false) : ");
		boolean isPrivateAccount=sc.nextBoolean();
		System.out.println("your a close friend (Write true or false) : ");
		boolean isCloseFriend=sc.nextBoolean();
		System.out.println("suggests friends based on mutual connections and account (Write true or false) : ");
		boolean mutualFriends =sc.nextBoolean();
		System.out.println("suggests friends based on mutual connections and account (Write in Years) : ");
		int mutualFriendsYear =sc.nextInt();
		
		sc.close();
		i.canViewAccount(isFollowing,isPrivateAccount,isCloseFriend);
		i.getSuggestionLevel( mutualFriends,  mutualFriendsYear);
		
		
		
	}

}
