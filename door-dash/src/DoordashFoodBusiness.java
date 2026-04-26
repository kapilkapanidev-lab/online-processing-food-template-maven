public class DoordashFoodBusiness extends FoodBusiness{

    @Override
    protected void validateOrder() {
        System.out.println("DOORDASH validate order");
    }

    @Override
    protected void sendDelivery() {
        System.out.println("DOORDASH send delivery");
    }

    @Override
    protected void receivePayment() {
        System.out.println("DOORDASH receive payment");
    }

    @Override
    protected void receiveOrder() {
        System.out.println("DOORDASH receive order");
    }

    @Override
    protected void showFoodAvailability() {
        System.out.println("DOORDASH show food availability");
    }
}
