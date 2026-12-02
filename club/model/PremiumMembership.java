package club.model;

public class PremiumMembership extends Membership implements Freezable
{
    private int frozendays=0;

    public PremiumMembership(String name, int months) 
    {
        super(name, months);
    }

    public PremiumMembership(String name) 
    {
        this(name, 1);
    }

    @Override
    public String type() 
    {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() 
    {
        return 2500;
    }

    @Override
    public double totalFee() 
    {
        double total=super.totalFee();

        if (months>=6) 
        {
            total=total-((total*10)/100);
        }
        
        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException
    {
        if (frozendays+days>MAX_FREEZE_DAYS) 
        {
            int remaining=MAX_FREEZE_DAYS-frozendays;

            throw new FreezeLimitException("Freeze limit exceeded: only "+remaining+" day(s) left");
        }

        frozendays=frozendays+days;
    }

    @Override
    public int getFrozenDays() 
    {
        return frozendays;
    }
}