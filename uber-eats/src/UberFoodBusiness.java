public class UberFoodBusiness extends FoodBusiness{
    @Override
    protected void validateOrder() {
        System.out.println("UBER Validate Order");
    }

    @Override
    protected void sendDelivery() {
        System.out.println("UBER Send Delivery");
    }

    @Override
    protected void receivePayment() {
        System.out.println("UBER Receive Payment");
    }

    @Override
    protected void receiveOrder() {
        System.out.println("UBER receive Order");
    }

    @Override
    protected void showFoodAvailability() {
        System.out.println("UBER Show Food Availability");
    }
}
