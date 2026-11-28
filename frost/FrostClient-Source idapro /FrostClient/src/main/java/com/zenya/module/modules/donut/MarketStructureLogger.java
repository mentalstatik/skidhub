package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.InfoSetting;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.market.DonutApiMarketClient;
import com.zenya.utils.market.MarketLedger;
import com.zenya.utils.market.RecentAuctionScanner;

/** Collects public auction observations for later robust price decisions. */
public final class MarketStructureLogger extends Module {
    private final ModeSetting source=new ModeSetting("Data Source","Auto","Auto","In-game","API");
    private final Setting<String> apiKey=new Setting<>("API Key","");
    private final InfoSetting status=new InfoSetting("Status","Idle");
    private final RecentAuctionScanner scanner=new RecentAuctionScanner(this::status);
    private final DonutApiMarketClient api=new DonutApiMarketClient();
    private int ticks,learned,nextExplore=20,targetedUntil=-1,lastScan;

    public MarketStructureLogger(){super("Market Structure Logger",Category.DONUT);
        setDescription("Learns DonutSMP auction prices, liquidity and trends from recent listings and optional API sales history.");
        addSetting(source);addSetting(apiKey);addSetting(status);
    }
    @Override public void onEnable(){ticks=learned=lastScan=0;nextExplore=20;targetedUntil=-1;scanner.reset();scanner.setSearchQuery("");status("Starting read-only market scan");}
    @Override public void onTick(){
        if(mc.player==null||mc.world==null){status("Join DonutSMP to collect market data");return;}
        ticks++;
        // The live auction is always the primary feed. API mode augments it
        // with completed sales; it never leaves the player responsible for
        // opening or refreshing /ah.
        int before=scanner.scans();
        var listings=scanner.tick();
        if(scanner.scans()!=before)MarketLedger.INSTANCE.recordAuctionPage(scanner.searchQuery(),listings);
        for(var listing:listings)if(MarketLedger.INSTANCE.record(listing.key(),listing.count(),listing.total(),"in-game-listing",listing.fingerprint()))learned++;
        rotateInterestingSearch();
        if(!source.is("In-game")&&!apiKey.getValue().isBlank()&&ticks%60==0)api.poll(apiKey.getValue(),this::status);
        if(ticks%100==0)status("Learned "+learned+" unique listings · "+MarketLedger.INSTANCE.strongest().size()+" active markets");
    }
    private void rotateInterestingSearch(){
        int scans=scanner.scans();if(scans==lastScan)return;lastScan=scans;
        if(targetedUntil>=0&&scans>=targetedUntil){scanner.setSearchQuery("");targetedUntil=-1;nextExplore=scans+24;return;}
        if(targetedUntil<0&&scans>=nextExplore){
            var pick=MarketLedger.INSTANCE.strongest().stream().filter(e->e.getValue().samples()>=12&&e.getValue().trend()>-.05).findFirst();
            if(pick.isPresent()){
                String id=pick.get().getKey(),path=id.contains(":")?id.substring(id.indexOf(':')+1):id;
                scanner.setSearchQuery(path.replace('_',' '));targetedUntil=scans+6;
            }else nextExplore=scans+12;
        }
    }
    private void status(String value){status.setValue(value);}
}
