package lab;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ResearchStation {
    private final List<Robot> robots = new ArrayList<>();

    public void register(Robot robot) { robots.add(Objects.requireNonNull(robot)); }
    public List<Robot> robots() { return List.copyOf(robots); }
}
