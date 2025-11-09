import dao.IDao;
import metier.MetierImpl;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MetierImplTest {

    @Test
    public void testCalcul(){
        IDao dao = new IDao() {
            @Override
            public double getValue() {
                return 10;
            }
        };

        MetierImpl metier = new MetierImpl();
        metier.setDao(dao);
        double result = metier.calcul();
        assertEquals(20.0, result, 0.001);
    }
}
