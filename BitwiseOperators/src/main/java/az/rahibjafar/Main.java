package az.rahibjafar;

public class Main {
    public static void main(String[] args) {
        Permissions permissions = new Permissions(Permissions.READ);

        permissions.add(Permissions.WRITE);

        System.out.println(permissions.has(Permissions.READ));
        System.out.println(permissions.has(Permissions.DELETE));

        permissions.remove(Permissions.READ);

        System.out.println(permissions.has(Permissions.READ));
        System.out.println(permissions.has(Permissions.DELETE));

        System.out.println(PermissionsWithShiftOperators.class.getName());

        PermissionsWithShiftOperators permissionsWithShiftOperators = new PermissionsWithShiftOperators(Permissions.READ);
        permissionsWithShiftOperators.add(Permissions.WRITE);
        System.out.println(permissionsWithShiftOperators.has(Permissions.READ));
        System.out.println(permissionsWithShiftOperators.has(Permissions.DELETE));
        permissionsWithShiftOperators.remove(Permissions.READ);
        System.out.println(permissionsWithShiftOperators.has(Permissions.READ));
        System.out.println(permissionsWithShiftOperators.has(Permissions.DELETE));
    }
}