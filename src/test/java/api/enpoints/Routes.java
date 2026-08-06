package api.enpoints;
/*
 *Create user  https://petstore.swagger.io/v2/user
 * Get user (get) https://petstore.swagger.io/v2/user/{username}
 * Update user (put) https://petstore.swagger.io/v2/user/{username}
 * Delete user (delete) https://petstore.swagger.io/v2/user/{username}
 * 
 * 
 * 
 */
public class Routes {
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	//User Module
	public static String post_url = base_url + "/user";
	public static String get_url = base_url + "/user/{username}";
	public static String put_url = base_url + "/user/{username}";
	public static String delete_url = base_url + "/user/{username}";
	
	//Store Module
	public static String get_inventory_url = base_url + "/store/inventory";
	public static String post_order_url = base_url + "/store/order";

}
