public class B1 {
    public boolean check(String password){
        if (password == null) throw new IllegalArgumentException("mat khau 0 đc để trống");

        if(password.length() > 20 && password.length() < 8  ){
            return false;
        }
        boolean hasUpperCase = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }
        return hasUpperCase & hasDigit;

        }
}
