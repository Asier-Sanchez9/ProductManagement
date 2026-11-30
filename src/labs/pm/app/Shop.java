/*
 * Copyright (c) 2026.
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License along with this program.  If not, see http://www.gnu.org/licenses/.
 */

package labs.pm.app;

import labs.pm.data.*;

import javax.swing.plaf.basic.BasicRadioButtonMenuItemUI;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * {@code Shop} class represents am aplication that ,anages Products
 * @version 4.0
 * @author oracle
 **/
public class Shop {

        public static void main(String[] args) {

            try {
                ProductManager pm = new ProductManager("es-ES");
//                System.setProperty("java.locale-providers","HOST,CLDR");

//                Product p1 = pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99), Rating.NOT_RATED);
//                pm.parseProduct("D,101,Tea,1.99,0,25/11/26");
//
//                pm.printProductReport(101);
//                pm.parseReview("101,4,Nice hot cup of tea");
//                pm.parseReview("101,1,Meh");
//                pm.parseReview("101,1,No esta tan bueno");
//                pm.parseReview("101,5,Is the best hot cup of tea i drink in all my life");
//                pm.parseReview("101,3,Not bad");
//                pm.parseReview("101,4,Really good");
//                p1 = pm.reviewProduct(101, Rating.FOUR_STAR, "Nice hot cup of tea");
//                p1 = pm.reviewProduct(p1, Rating.ONE_STAR, "Meh");
//                p1 = pm.reviewProduct(p1, Rating.ONE_STAR, "No esta tan bueno");
//                p1 = pm.reviewProduct(p1, Rating.FIVE_STAR, "Is the best hot cup of tea i drink in all my life");
//                p1 = pm.reviewProduct(p1, Rating.THREE_STAR, "Not bad");
//                p1 = pm.reviewProduct(p1, Rating.FOUR_STAR, "Really good");

                pm.printProductReport(101);
                pm.printProductReport(102);
                pm.printProductReport(103);
                pm.printProductReport(104);
                pm.printProductReport(105);
                pm.printProductReport(106);

                pm.createProduct(164,"Kombucha",BigDecimal.valueOf(1.99),Rating.NOT_RATED);
                pm.reviewProduct(164,Rating.TWO_STAR,"Looks like tea but east");
                pm.reviewProduct(164,Rating.FIVE_STAR,"No looks like tea but east");
                pm.reviewProduct(164,Rating.FOUR_STAR,"No shit");
                pm.reviewProduct(164,Rating.ONE_STAR,"Shit");
                pm.printProductReport(164);

                pm.dumpData();
                pm.restoreData();

//                Comparator<Product> priceSorter = (pr1, pr2) ->
//                        pr2.getPrice().compareTo(pr1.getPrice());
//
//                Comparator<Product> ratingSorter = (pr1, pr2) ->
//                        pr2.getRating().ordinal() - pr1.getRating().ordinal();
//
//                pm.printProducts(p -> p.getPrice().floatValue() < 3,
//                        priceSorter);
//                pm.printProducts(p -> p.getPrice().floatValue() < 4,
//                        priceSorter.thenComparing(ratingSorter).reversed());
//
//                pm.getDiscounts().forEach((k,v) -> System.out.println(k + "\t" + v));

                pm.printProducts(p -> p.getPrice().floatValue() < 2,
                                    (p1,p2) ->
                                            p2.getRating().ordinal() - p1.getRating().ordinal());

            } catch (ProductManagerException e) {
                    Throwable cause = e.getCause();
            }

        }

}