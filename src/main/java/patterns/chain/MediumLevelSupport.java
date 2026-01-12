package patterns.chain;

public class MediumLevelSupport extends Handler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == SupportRequest.Level.MEDIUM;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println(
                "Запрос обработан поддержкой среднего уровня: " +
                        request.getMessage()
        );
    }
}