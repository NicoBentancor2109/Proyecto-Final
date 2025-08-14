package com.videogames.test_suites;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import com.videogames.GameTest;
import com.videogames.GameListTest;


@Suite
@SelectClasses({GameTest.class, GameListTest.class})
public class VideoGameTestSuite {
}