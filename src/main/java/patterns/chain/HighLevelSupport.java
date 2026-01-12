package patterns.chain;

public class HighLevelSupport extends Handler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == SupportRequest.Level.HIGH;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println(
                "Запрос обработан поддержкой высокого уровня: " +
                        request.getMessage()
        );
    }
}