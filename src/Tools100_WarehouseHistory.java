import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Tools100_WarehouseHistory{
	static final int ColItemCd							=  0;
	static final int ColItemName						=  1;
	static final int ColExpDate						=  2;
	static final int ColLot							=  3;
	static final int ColStrQty							=  4;
	static final int ColArrivalTotalQty				=  5;
	static final int ColShipTotalQty					=  6;
	static final int ColAdjustTotalQty				=  7;
	static final int ColEndQty							=  8;
	static final int ColEndToNowArrivalTotalQty		=  9;
	static final int ColEndToNowShipTotalQty			= 10;
	static final int ColEndToNowAdjustTotalQty		= 11;
	static final int ColNowQty							= 12;
	static final int ColMinTgtDate					= 13;
	static final int ColMaxTgtDate					= 14;
	
	static final int ColSearchClWh			= 0;
	static final int ColSearchClCd			= 1;
	static final int ColSearchTgtDateStr		= 2;
	static final int ColSearchTgtDateEnd		= 3;
	static final int ColSearchSumMode			= 4;
	static final int ColSearchTgtItemCd		= 5;
	
	static final String[][] SumMode	= {{"商品単位","商品・ロット・賞味期限単位"},{"Item","Lot"},{"商品単位","商品・ロット・賞味期限単位"}};
	
	public static Object[][] RtWarehouseHistory(){
		Object[][] Rt = {
				 {"ItemCd"					,ColItemCd						,"String"	,"商品コード"		,"key"	}
				,{"Itemname"				,ColItemName					,"String"	,"商品名"			,""		}
				,{"ExpDate"					,ColExpDate					,"Date"		,"賞味期限"			,"key"	}
				,{"Lot"						,ColLot						,"String"	,"ロット"			,"key"	}
				,{"StrQty"					,ColStrQty						,"int"		,"開始在庫数"		,""		}
				,{"ArrivalTotalQty"			,ColArrivalTotalQty			,"int"		,"期間中入荷数"		,""		}
				,{"ShipTotalQty"			,ColShipTotalQty				,"int"		,"期間中出荷数"		,""		}
				,{"AdjustTotalQty"			,ColAdjustTotalQty			,"int"		,"期間中調整数"		,""		}
				,{"EndQty"					,ColEndQty						,"int"		,"終了在庫数"		,""		}
				,{"EndToNowArrivalTotalQty"	,ColEndToNowArrivalTotalQty	,"int"		,"終了～現在入荷数"	,""		}
				,{"EndToNowShipTotalQty"	,ColEndToNowShipTotalQty		,"int"		,"終了～現在出荷数"	,""		}
				,{"EndToNowAdjustTotalQty"	,ColEndToNowAdjustTotalQty	,"int"		,"終了～現在調整数"	,""		}
				,{"NowQty"					,ColNowQty						,"int"		,"現在在庫数"		,""		}
				,{"TgtDateMin"				,ColMinTgtDate				,"Date"		,"対象日最小"		,""		}
				,{"TgtDateMax"				,ColMaxTgtDate				,"Date"		,"対象日最大"		,""		}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
					 {"String"		,null	,"Exact"		,ColSearchClWh			,B100_DefaultVariable.SearchWhList	,"担当倉庫"					,""		}
					,{"String"		,null	,"Exact"		,ColSearchClCd			,B100_DefaultVariable.SearchClList	,"荷主CD"					,""		}
					,{"Date"		,null	,"RangeStr"		,ColSearchTgtDateStr		,""										,"検索範囲"					,"開始"	}
					,{"Date"		,null	,"RangeEnd"		,ColSearchTgtDateEnd		,""										,"検索範囲"					,"終了"	}
					,{"String"		,null	,"Exact"		,ColSearchSumMode			,Tools100_WarehouseHistory.SumMode		,"集計区分"					,""		}
					,{"String"		,null	,"Exact"		,ColSearchTgtItemCd			,""									,"対象商品"					,""		}
					};		
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	
	public static Object[][] WarehouseHistory(String ClWh,String ClCd,String TgtDateStr,String TgtDateEnd,String SumMode,String TgtItemCd){
		if(null==SumMode||"".equals(SumMode)) {SumMode	= "Lot";} 
		
		if(!"LOT".equals(SumMode.toUpperCase())) {SumMode	= "Item";}else {SumMode	= "Lot";}
		if(null==TgtItemCd) {TgtItemCd="";}
		
		if(null==ClWh||"".equals(ClWh)) {ClWh	= A00000_Main.ClWh;}
		if(null==ClCd||"".equals(ClCd)) {ClCd	= A00000_Main.ClCd;}
		TgtDateStr	= B100_TextControl.TextToDate(TgtDateStr);
		TgtDateEnd	= B100_TextControl.TextToDate(TgtDateEnd);
		
		String now_Date = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
		
		if("".equals(TgtDateStr)) {TgtDateStr = now_Date;}
		if("".equals(TgtDateEnd)) {TgtDateEnd = now_Date;}
		
		//現在の在庫取得
		Object[][] StockRt 								= StockRt(ClWh,ClCd,SumMode,TgtItemCd);
		//開始から現在までの実績取得
		Object[][] FromDateToNowDate_AdjustRt			= AdjustRt(ClWh,ClCd,TgtDateStr,now_Date,SumMode,TgtItemCd);
		Object[][] FromDateToNowDate_ArrivalMsRt		= ArrivalMsRt(ClWh,ClCd,TgtDateStr,now_Date,SumMode,TgtItemCd);
		Object[][] FromDateToNowDate_ShipPlovisionRt	= ShipPlovisionRt(ClWh,ClCd,TgtDateStr,now_Date,SumMode,TgtItemCd);
		
		ArrayList<String> ItemCdList	= new ArrayList<String>();
		ArrayList<String> ItemNameList	= new ArrayList<String>();
		ArrayList<String> ExpDateList	= new ArrayList<String>();
		ArrayList<String> LotList		= new ArrayList<String>();
		ArrayList<Integer> NowQtyList	= new ArrayList<Integer>();
		String MinTgtDate	= TgtDateEnd;
		String MaxTgtDate	= TgtDateStr;
		boolean DateCheckFg	= false;
		
		for(int i=0;i<StockRt.length;i++) {
			boolean UnHitFg = true;
			for(int i01=0;i01<ItemCdList.size();i01++) {
				if(
					ItemCdList.get(i01).equals((String)StockRt[i][ColStockRtItemCd])			//商品コード
					&&LotList.get(i01).equals((String)StockRt[i][ColStockRtLot])				//ロット
					&&ExpDateList.get(i01).equals((String)StockRt[i][ColStockRtExpdate])		//消費期限
					) {
					UnHitFg = false;
					i01=ItemCdList.size()+1;
				}
			}
			if(UnHitFg) {
				ItemCdList.add((String)StockRt[i][ColStockRtItemCd]);			//商品コード
				LotList.add((String)StockRt[i][ColStockRtLot]);				//ロット
				ExpDateList.add((String)StockRt[i][ColStockRtExpdate]);		//消費期限
				ItemNameList.add((String)StockRt[i][ColStockRtItemName01]);	//商品表記名
				NowQtyList.add((int)StockRt[i][ColStockRtQty]);	//現在在庫数
			}
		}
		
		for(int i=0;i<FromDateToNowDate_AdjustRt.length;i++) {
			boolean UnHitFg = true;
			for(int i01=0;i01<ItemCdList.size();i01++) {
				if(
					ItemCdList.get(i01).equals((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtItemCd])			//商品コード
					&&LotList.get(i01).equals((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtLot])				//ロット
					&&ExpDateList.get(i01).equals((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtExpDate])		//消費期限
					) {
					UnHitFg = false;
					i01=ItemCdList.size()+1;
				}
			}
			if(UnHitFg) {
				ItemCdList.add((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtItemCd]);			//商品コード
				LotList.add((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtLot]);				//ロット
				ExpDateList.add((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtExpDate]);		//消費期限
				ItemNameList.add((String)FromDateToNowDate_AdjustRt[i][ColAdjustRtItemName01]);	//商品表記名
				NowQtyList.add(0);	//現在在庫数
			}
		}
		
		for(int i=0;i<FromDateToNowDate_ArrivalMsRt.length;i++) {
			boolean UnHitFg = true;
			for(int i01=0;i01<ItemCdList.size();i01++) {
				if(
					ItemCdList.get(i01).equals((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtItemCd])			//商品コード
					&&LotList.get(i01).equals((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtLot])				//ロット
					&&ExpDateList.get(i01).equals((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtExpDate])		//消費期限
					) {
					UnHitFg = false;
					i01=ItemCdList.size()+1;
				}
			}
			if(UnHitFg) {
				ItemCdList.add((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtItemCd]);		//商品コード
				LotList.add((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtLot]);				//ロット
				ExpDateList.add((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtExpDate]);	//消費期限
				ItemNameList.add((String)FromDateToNowDate_ArrivalMsRt[i][ColArrivalMsRtItemName]);	//商品表記名
				NowQtyList.add(0);	//現在在庫数
			}
		}
		
		for(int i=0;i<FromDateToNowDate_ShipPlovisionRt.length;i++) {
			boolean UnHitFg = true;
			for(int i01=0;i01<ItemCdList.size();i01++) {
				if(
					ItemCdList.get(i01).equals((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipItemCd])			//商品コード
					&&LotList.get(i01).equals((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipLot])				//ロット
					&&ExpDateList.get(i01).equals((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipExpdate])		//消費期限
					) {
					UnHitFg = false;
					i01=ItemCdList.size()+1;
				}
			}
			if(UnHitFg) {
				ItemCdList.add((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipItemCd]);		//商品コード
				LotList.add((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipLot]);			//ロット
				ExpDateList.add((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipExpdate]);	//消費期限
				ItemNameList.add((String)FromDateToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtItemName]);		//商品表記名
				NowQtyList.add(0);	//現在在庫数
			}
		}
		
		Object[][] RtWarehouseHistory	= RtWarehouseHistory();
		Object[][] Rt = new Object[ItemCdList.size()][RtWarehouseHistory.length];
		
		for(int i=0;i<ItemCdList.size();i++) {
			for(int i01=0;i01<RtWarehouseHistory.length;i01++) {
				switch((int)RtWarehouseHistory[i01][1]) {
					case ColItemCd:
						Rt[i][i01]	= ItemCdList.get(i);
						break;
					case ColItemName:
						Rt[i][i01]	= ItemNameList.get(i);
						break;
					case ColExpDate:
						Rt[i][i01]	= ExpDateList.get(i);
						break;
					case ColLot:
						Rt[i][i01]	= LotList.get(i);
						break;
					case ColNowQty:
						Rt[i][i01]	= NowQtyList.get(i);
						break;
					case ColMinTgtDate:
						Rt[i][i01]	= "";
						break;
					case ColMaxTgtDate:
						Rt[i][i01]	= "";
						break;
					default:
						Rt[i][i01]	= (int)0;
						break;
				}
			}
		}
		//最終日1日進めて現在までの入出荷調整実績取得
		String CheckDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtmTimestamp2(TgtDateEnd)[0], 1))[0];
		Object[][] EndToNowDate_AdjustRt			= AdjustRt(ClWh,ClCd,CheckDate,now_Date,SumMode,TgtItemCd);
		Object[][] EndToNowDate_ArrivalMsRt			= ArrivalMsRt(ClWh,ClCd,CheckDate,now_Date,SumMode,TgtItemCd);
		Object[][] EndToNowDate_ShipPlovisionRt		= ShipPlovisionRt(ClWh,ClCd,CheckDate,now_Date,SumMode,TgtItemCd);
		
		for(int i=0;i<EndToNowDate_AdjustRt.length;i++) {
			for(int i01=0;i01<Rt.length;i01++) {
				if(
					((String)Rt[i01][ColItemCd]).equals((String)EndToNowDate_AdjustRt[i][ColAdjustRtItemCd])		//商品コード
					&&((String)Rt[i01][ColLot]).equals((String)EndToNowDate_AdjustRt[i][ColAdjustRtLot])				//ロット
					&&((String)Rt[i01][ColExpDate]).equals((String)EndToNowDate_AdjustRt[i][ColAdjustRtExpDate])	//消費期限
					) {
					Rt[i01][ColEndToNowAdjustTotalQty]	= (int)EndToNowDate_AdjustRt[i][ColAdjustRtAdjustQty];	//終了～現在調整数
					i01=Rt.length+1;
				}
				
			}
		}
		
		for(int i=0;i<EndToNowDate_ArrivalMsRt.length;i++) {
			for(int i01=0;i01<Rt.length;i01++) {
				if(
					((String)Rt[i01][ColItemCd]).equals((String)EndToNowDate_ArrivalMsRt[i][ColArrivalMsRtItemCd])			//商品コード
					&&((String)Rt[i01][ColLot]).equals((String)EndToNowDate_ArrivalMsRt[i][ColArrivalMsRtLot])				//ロット
					&&((String)Rt[i01][ColExpDate]).equals((String)EndToNowDate_ArrivalMsRt[i][ColArrivalMsRtExpDate])		//消費期限
					) {
					Rt[i01][ColEndToNowArrivalTotalQty]	= (int)EndToNowDate_ArrivalMsRt[i][ColArrivalMsRtActualQty];		//終了～現在入荷数
					i01=Rt.length+1;
				}
			}
		}
		
		for(int i=0;i<EndToNowDate_ShipPlovisionRt.length;i++) {
			for(int i01=0;i01<Rt.length;i01++) {
				if(
					((String)Rt[i01][ColItemCd]).equals((String)EndToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipItemCd])		//商品コード
					&&((String)Rt[i01][ColLot]).equals((String)EndToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipLot])				//ロット
					&&((String)Rt[i01][ColExpDate]).equals((String)EndToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipExpdate])	//消費期限
					) {
					Rt[i01][ColEndToNowShipTotalQty]	= (int)EndToNowDate_ShipPlovisionRt[i][ColShipPlovisionRtShipQty];				//終了～現在出荷数
					i01=Rt.length+1;
				}
			}
		}
		
		//開始～終了までの入出荷調整実績取得
		Object[][] FromTo_AdjustRt			= AdjustRt(ClWh,ClCd,TgtDateStr,TgtDateEnd,SumMode,TgtItemCd);
		Object[][] FromTo_ArrivalMsRt			= ArrivalMsRt(ClWh,ClCd,TgtDateStr,TgtDateEnd,SumMode,TgtItemCd);
		Object[][] FromTo_ShipPlovisionRt		= ShipPlovisionRt(ClWh,ClCd,TgtDateStr,TgtDateEnd,SumMode,TgtItemCd);
		
		for(int i=0;i<FromTo_AdjustRt.length;i++) {
			DateCheckFg	= true;
			if(0>B100_DateTimeControl.ddif(B100_DateTimeControl.dtmTimestamp2(MinTgtDate)[0], B100_DateTimeControl.dtmTimestamp2((String)FromTo_AdjustRt[i][ColAdjustRtMinTgtDate])[0])){
				MinTgtDate = (String)FromTo_AdjustRt[i][ColAdjustRtMinTgtDate];
			}
			if(0<B100_DateTimeControl.ddif(B100_DateTimeControl.dtmTimestamp2(MaxTgtDate)[0], B100_DateTimeControl.dtmTimestamp2((String)FromTo_AdjustRt[i][ColAdjustRtMaxTgtDate])[0])){
				MaxTgtDate = (String)FromTo_AdjustRt[i][ColAdjustRtMaxTgtDate];
			}
			
			for(int i01=0;i01<Rt.length;i01++) {
				if(
					((String)Rt[i01][ColItemCd]).equals((String)FromTo_AdjustRt[i][ColAdjustRtItemCd])		//商品コード
					&&((String)Rt[i01][ColLot]).equals((String)FromTo_AdjustRt[i][ColAdjustRtLot])			//ロット
					&&((String)Rt[i01][ColExpDate]).equals((String)FromTo_AdjustRt[i][ColAdjustRtExpDate])	//消費期限
					) {
					Rt[i01][ColAdjustTotalQty]	= (int)FromTo_AdjustRt[i][ColAdjustRtAdjustQty];			//期間中調整数
					i01=Rt.length+1;
				}
			}
		}
		
		for(int i=0;i<FromTo_ArrivalMsRt.length;i++) {
			DateCheckFg	= true;
			if(0>B100_DateTimeControl.ddif(B100_DateTimeControl.dtmTimestamp2(MinTgtDate)[0], B100_DateTimeControl.dtmTimestamp2((String)FromTo_ArrivalMsRt[i][ColArrivalMsRtMinTgtDate])[0])){
				MinTgtDate = (String)FromTo_ArrivalMsRt[i][ColArrivalMsRtMinTgtDate];
			}
			if(0<B100_DateTimeControl.ddif(B100_DateTimeControl.dtmTimestamp2(MaxTgtDate)[0], B100_DateTimeControl.dtmTimestamp2((String)FromTo_ArrivalMsRt[i][ColArrivalMsRtMaxTgtDate])[0])){
				MaxTgtDate = (String)FromTo_ArrivalMsRt[i][ColArrivalMsRtMaxTgtDate];
			}
			for(int i01=0;i01<Rt.length;i01++) {
				if(
					((String)Rt[i01][ColItemCd]).equals((String)FromTo_ArrivalMsRt[i][ColArrivalMsRtItemCd])			//商品コード
					&&((String)Rt[i01][ColLot]).equals((String)FromTo_ArrivalMsRt[i][ColArrivalMsRtLot])					//ロット
					&&((String)Rt[i01][ColExpDate]).equals((String)FromTo_ArrivalMsRt[i][ColArrivalMsRtExpDate])		//消費期限
					) {
					Rt[i01][ColArrivalTotalQty]	= (int)FromTo_ArrivalMsRt[i][ColArrivalMsRtActualQty];				//期間中入荷数
					i01=Rt.length+1;
				}
			}
		}
		
		for(int i=0;i<FromTo_ShipPlovisionRt.length;i++) {
			DateCheckFg	= true;
			if(0>B100_DateTimeControl.ddif(B100_DateTimeControl.dtmTimestamp2(MinTgtDate)[0], B100_DateTimeControl.dtmTimestamp2((String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtMinTgtDate])[0])){
				MinTgtDate = (String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtMinTgtDate];
			}
			if(0<B100_DateTimeControl.ddif(B100_DateTimeControl.dtmTimestamp2(MaxTgtDate)[0], B100_DateTimeControl.dtmTimestamp2((String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtMaxTgtDate])[0])){
				MaxTgtDate = (String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtMaxTgtDate];
			}
			for(int i01=0;i01<Rt.length;i01++) {
				if(
					((String)Rt[i01][ColItemCd]).equals((String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtShipItemCd])			//商品コード
					&&((String)Rt[i01][ColLot]).equals((String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtShipLot])				//ロット
					&&((String)Rt[i01][ColExpDate]).equals((String)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtShipExpdate])		//消費期限
					) {
					Rt[i01][ColShipTotalQty]	= (int)FromTo_ShipPlovisionRt[i][ColShipPlovisionRtShipQty];						//期間中出荷数
					i01=Rt.length+1;
				}
			}
		}
		
		//現在在庫から終了時在庫、開始時在庫を計算して格納 対象範囲日の最小最大格納
		for(int i=0;i<Rt.length;i++) {
			if(DateCheckFg) {
				Rt[i][ColMinTgtDate]	= MinTgtDate;
				Rt[i][ColMaxTgtDate]	= MaxTgtDate;
			}
			
			int EndStock = (int)Rt[i][ColNowQty]-(int)Rt[i][ColEndToNowArrivalTotalQty]+(int)Rt[i][ColEndToNowShipTotalQty]-(int)Rt[i][ColEndToNowAdjustTotalQty];
			int StrStock = EndStock-(int)Rt[i][ColArrivalTotalQty]+(int)Rt[i][ColShipTotalQty]-(int)Rt[i][ColAdjustTotalQty];
			
			Rt[i][ColStrQty]	= StrStock;
			Rt[i][ColEndQty]	= EndStock;
		}
		
		return Rt;
	}
	
	static final int ColStockRtClCd			=  0;	//荷主コード
	static final int ColStockRtCLName			=  1;	//荷主表記名
	static final int ColStockRtWhCd			=  2;	//倉庫コード
	static final int ColStockRtClWHName		=  3;	//担当倉庫名
	static final int ColStockRtClGpCD			=  4;	//荷主グループCD
	static final int ColStockRtClGpName		=  5;	//グループ名1
	static final int ColStockRtItemCd			=  6;	//商品コード
	static final int ColStockRtLot			=  7;	//ロット
	static final int ColStockRtExpdate		=  8;	//消費期限
	static final int ColStockRtActualDate	=  9;	//入荷実績日
	static final int ColStockRtQty			= 10;	//数量
	static final int ColStockRtShipPlanQty	= 11;	//引当済数
	static final int ColStockRtPossibleQty	= 12;	//出荷可能数
	static final int ColStockRtItemName		= 13;	//商品名
	static final int ColStockRtItemName01	= 14;	//商品表記名
	static final int ColStockRtItemName02	= 15;	//商品正式名
	static final int ColStockRtItemName03	= 16;	//商品略名
	static final int ColStockRtClItemCd		= 17;	//荷主商品コード
	static final int ColStockRtJanCd			= 18;	//ソースマーク_BCD（バラ）
	static final int ColStockRtItemMdNo		= 19;	//商品型番
	static final int ColStockRtCtUnitQty		= 20;	//カートン入数
	static final int ColStockRtCsUnitQty		= 21;	//ケース入数
	static final int ColStockRtPlUnitQty		= 22;	//パレット入数
	static final int ColStockRtUnitName		= 23;	//商品単位
	static final int ColStockRtCtUnitName	= 24;	//カートン商品単位
	static final int ColStockRtCsUnitName	= 25;	//ケース商品単位
	static final int ColStockRtPlUnitName	= 26;	//パレット商品単位
	
	private static Object[][] RtStockRt(){
		Object[][] Rt = {
				 {"ClCd"			,ColStockRtClCd				,"String"	,"荷主コード"		,"key"	}
				,{"CLName"			,ColStockRtCLName				,"String"	,"荷主表記名"		,""		}
				,{"WhCd"			,ColStockRtWhCd				,"String"	,"倉庫コード"		,"key"	}
				,{"ClWHName"		,ColStockRtClWHName			,"String"	,"担当倉庫名"		,""		}
				,{"ClGpCD"			,ColStockRtClGpCD				,"String"	,"荷主グループCD"	,"key"	}
				,{"ClGpName"		,ColStockRtClGpName			,"String"	,"グループ名1"		,""		}
				,{"ItemCd"			,ColStockRtItemCd				,"String"	,"商品コード"		,"key"	}
				,{"Lot"				,ColStockRtLot				,"String"	,"ロット"			,"key"	}
				,{"Expdate"			,ColStockRtExpdate			,"Date"		,"消費期限"			,"key"	}
				,{"ActualDate"		,ColStockRtActualDate		,"Date"		,"入荷実績日"		,""		}
				,{"Qty"				,ColStockRtQty				,"int"		,"数量"				,""		}
				,{"ShipPlanQty"		,ColStockRtShipPlanQty		,"int"		,"引当済数"			,""		}
				,{"PossibleQty"		,ColStockRtPossibleQty		,"int"		,"出荷可能数"		,""		}
				,{"ItemName"		,ColStockRtItemName			,"String"	,"商品名"			,""		}
				,{"ItemName01"		,ColStockRtItemName01		,"String"	,"商品表記名"		,""		}
				,{"ItemName02"		,ColStockRtItemName02		,"String"	,"商品正式名"		,""		}
				,{"ItemName03"		,ColStockRtItemName03		,"String"	,"商品略名"			,""		}
				,{"ClItemCd"		,ColStockRtClItemCd			,"String"	,"荷主商品コード"	,""		}
				,{"JanCd"			,ColStockRtJanCd				,"String"	,"BCD（バラ）"		,""		}
				,{"ItemMdNo"		,ColStockRtItemMdNo			,"String"	,"商品型番"			,""		}
				,{"CtUnitQty"		,ColStockRtCtUnitQty			,"int"		,"カートン入数"		,""		}
				,{"CsUnitQty"		,ColStockRtCsUnitQty			,"int"		,"ケース入数"		,""		}
				,{"PlUnitQty"		,ColStockRtPlUnitQty			,"int"		,"パレット入数"		,""		}
				,{"UnitName"		,ColStockRtUnitName			,"String"	,"商品単位"			,""		}
				,{"CtUnitName"		,ColStockRtCtUnitName		,"String"	,"カートン商品単位"	,""		}
				,{"CsUnitName"		,ColStockRtCsUnitName		,"String"	,"ケース商品単位"	,""		}
				,{"PlUnitName"		,ColStockRtPlUnitName		,"String"	,"パレット商品単位"	,""		}
				};
		Rt = B100_LanguageControl.RtControl(Rt); 
		return Rt;
	}
	
	//現在の在庫取得
	private static Object[][] StockRt(String ClWh,String ClCd,String SumMode,String TgtItemCd) {
		Object[][] RtStockRt	= RtStockRt();
		
		Object[][] Rt = new Object[0][RtStockRt.length];
		
		String sql = "select \n"
				+"(WW0015Stock.ClCd) as ClCd,\n"						//荷主コード
				+"max(KM0030_CLIENTMST.CLName01) as CLName,\n"			//荷主表記名
				+"(WW0015Stock.WhCd) as WhCd,\n"						//倉庫コード
				+"max(KM0010_WHMST.WHName) as ClWHName,\n"				//担当倉庫名
				+"(KM0030_CLIENTMST.ClGpCD) as ClGpCD,\n"				//荷主グループCD
				+"max(KM0031_CLIENT_GROUP.ClGpName01) as ClGpName,\n"	//グループ名1
				+"(WW0015Stock.ItemCd) as ItemCd,\n"					//商品コード
				+"max(WW0015Stock.Lot) as Lot,\n"						//ロット
				+"max(WW0015Stock.Expdate) as Expdate,\n"				//消費期限
				+"max(WW0015Stock.ActualDate) as ActualDate,\n"			//入荷実績日
				+"sum(WW0015Stock.Qty) as Qty,\n"						//数量
				+"sum(WW0015Stock.ShipPlanQty) as ShipPlanQty,\n"		//引当済数
				+"sum(WW0015Stock.PossibleQty) as PossibleQty,\n"		//出荷可能数
				+"max(WW0015Stock.ItemName) as ItemName,\n"				//商品名
				+"max(KM0060_ITEMMST.ItemName01) as ItemName01,\n"		//商品表記名
				+"max(KM0060_ITEMMST.ItemName02) as ItemName02,\n"		//商品正式名
				+"max(KM0060_ITEMMST.ItemName03) as ItemName03,\n"		//商品略名
				+"max(WW0015Stock.ClItemCd) as ClItemCd,\n"				//荷主商品コード
				+"max(WW0015Stock.JanCd) as JanCd,\n"					//ソースマーク_BCD（バラ）
				+"max(WW0015Stock.ItemMdNo) as ItemMdNo,\n"				//商品型番
				+"max(KM0061_ITEMMSTSUB.CtQty) as CtUnitQty,\n"			//カートン入数
				+"max(KM0061_ITEMMSTSUB.CsQty) as CsUnitQty,\n"			//ケース入数
				+"max(KM0061_ITEMMSTSUB.PlQty) as PlUnitQty,\n"			//パレット入数
				+"max(KM0060_ITEMMST.UnitName) as UnitName,\n"			//商品単位
				+"max(KM0061_ITEMMSTSUB.CtUnitName) as CtUnitName,\n"	//カートン商品単位
				+"max(KM0061_ITEMMSTSUB.CsUnitName) as CsUnitName,\n"	//ケース商品単位
				+"max(KM0061_ITEMMSTSUB.PlUnitName) as PlUnitName \n"	//パレット商品単位
				+ " from "+A00000_Main.MySqlDefaultSchemaWANKO+".WW0015Stock"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0030_CLIENTMST"
				+ " on("
				+ " WW0015Stock.WhCd = KM0030_CLIENTMST.WHCD"
				+ " and WW0015Stock.ClCd = KM0030_CLIENTMST.cl_cd"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0031_CLIENT_GROUP"
				+ " on("
				+ " KM0030_CLIENTMST.ClGpCD = KM0031_CLIENT_GROUP.ClGpCD"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST"
				+ " on("
				+ " WW0015Stock.WhCd = KM0010_WHMST.WHCD"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0060_ITEMMST"
				+ " on("
				+ " KM0030_CLIENTMST.ClGpCD = KM0060_ITEMMST.ClGpCd"
				+ " and WW0015Stock.ItemCd = KM0060_ITEMMST.ItemCd"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0061_ITEMMSTSUB \n"
				+ " on("
				+ " KM0060_ITEMMST.ClGpCd = KM0061_ITEMMSTSUB.ClGpCd"
				+ " and KM0060_ITEMMST.ItemCd = KM0061_ITEMMSTSUB.ItemCd"
				+ ")\n"
				+ " where WW0015Stock.ClCd = ? \n"
				+ " and WW0015Stock.WhCd = ? \n";
		if(!"".equals(TgtItemCd)) {
			sql = sql + " and WW0015Stock.ItemCd = ? \n";
		}
		
		if("Lot".equals(SumMode)) {
			sql = sql + " group by WW0015Stock.ClCd,WW0015Stock.WhCd,KM0030_CLIENTMST.ClGpCD,WW0015Stock.ItemCd,WW0015Stock.Expdate,WW0015Stock.Lot \n";
			sql = sql + " order by WW0015Stock.ClCd,WW0015Stock.WhCd,KM0030_CLIENTMST.ClGpCD,WW0015Stock.ItemCd,WW0015Stock.Expdate,WW0015Stock.Lot \n";
		}else {
			sql = sql + " group by WW0015Stock.ClCd,WW0015Stock.WhCd,KM0030_CLIENTMST.ClGpCD,WW0015Stock.ItemCd \n";
			sql = sql + " order by WW0015Stock.ClCd,WW0015Stock.WhCd,KM0030_CLIENTMST.ClGpCD,WW0015Stock.ItemCd \n";
		}
		
		//System.out.println(sql);
		
		A100_DbConnect.DB_CONN("NYANKO");
		ResultSet rset01 = null;
		PreparedStatement stmt01 = null;
		try {
			stmt01 = A100_DbConnect.conn.prepareStatement(sql);
			stmt01.setString(1, ""+ClCd+"");
			stmt01.setString(2, ""+ClWh+"");
			if(!"".equals(TgtItemCd)) {
				stmt01.setString(3, ""+TgtItemCd+"");
			}
			rset01 = stmt01.executeQuery();
			
			Rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtStockRt);
			
			if("Lot".equals(SumMode)) {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColStockRtActualDate]	= "";
				}
			}else {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColStockRtLot]			= "";
					Rt[i][ColStockRtExpdate]		= "";
					Rt[i][ColStockRtActualDate]	= "";
				}
			}
			
			if(rset01!=null){rset01.close();}
			if(stmt01!=null){stmt01.close();}
		}catch (SQLException e) {
			e.printStackTrace();
		}finally{
			try {
				if(rset01!=null){rset01.close();}
				if(stmt01!=null){stmt01.close();}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		A100_DbConnect.close();
		
		return Rt;
	}
	
	//対象期間の在庫調整履歴取得
	static final int ColAdjustRtClCd			=  0;		//荷主コード
	static final int ColAdjustRtCLName		=  1;		//荷主名
	static final int ColAdjustRtWhCd			=  2;		//倉庫コード
	static final int ColAdjustRtClWHName		=  3;		//担当倉庫名
	static final int ColAdjustRtClGpCD		=  4;		//荷主グループCD
	static final int ColAdjustRtClGpName		=  5;		//グループ名
	static final int ColAdjustRtItemCd		=  6;		//調整元商品CD
	static final int ColAdjustRtItemName01	=  7;		//商品表記名
	static final int ColAdjustRtItemName02	=  8;		//商品正式名
	static final int ColAdjustRtItemName03	=  9;		//商品略名
	static final int ColAdjustRtCtUnitQty	= 10;		//カートン入数
	static final int ColAdjustRtCsUnitQty	= 11;		//ケース入数
	static final int ColAdjustRtPlUnitQty	= 12;		//パレット入数
	static final int ColAdjustRtUnitName		= 13;		//商品単位
	static final int ColAdjustRtCtUnitName	= 14;		//カートン商品単位
	static final int ColAdjustRtCsUnitName	= 15;		//ケース商品単位
	static final int ColAdjustRtPlUnitName	= 16;		//パレット商品単位
	static final int ColAdjustRtLot			= 17;		//調整元ロット
	static final int ColAdjustRtExpDate		= 18;		//調整元賞味期限
	static final int ColAdjustRtActualDate	= 19;		//調整元入荷日
	static final int ColAdjustRtAdjustQty	= 20;		//調整数
	static final int ColAdjustRtMinTgtDate	= 21;		//対象日最小
	static final int ColAdjustRtMaxTgtDate	= 22;		//対象日最大
	
	private static Object[][] RtAdjustRt(){
		Object[][] Rt = {
				 {"ClCd"		,ColAdjustRtClCd			,"String"	,"荷主コード"		,"key"	}
				,{"CLName"		,ColAdjustRtCLName		,"String"	,"荷主名"			,""		}
				,{"WhCd"		,ColAdjustRtWhCd			,"String"	,"倉庫コード"		,"key"	}
				,{"ClWHName"	,ColAdjustRtClWHName		,"String"	,"担当倉庫名"		,""		}
				,{"ClGpCD"		,ColAdjustRtClGpCD		,"String"	,"荷主グループCD"	,"key"	}
				,{"ClGpName"	,ColAdjustRtClGpName		,"String"	,"グループ名"		,""		}
				,{"ItemCd"		,ColAdjustRtItemCd		,"String"	,"調整元商品CD"		,"key"	}
				,{"ItemName01"	,ColAdjustRtItemName01	,"String"	,"商品表記名"		,""		}
				,{"ItemName02"	,ColAdjustRtItemName02	,"String"	,"商品正式名"		,""		}
				,{"ItemName03"	,ColAdjustRtItemName03	,"String"	,"商品略名"			,""		}
				,{"CtUnitQty"	,ColAdjustRtCtUnitQty	,"int"		,"カートン入数"		,""		}
				,{"CsUnitQty"	,ColAdjustRtCsUnitQty	,"int"		,"ケース入数"		,""		}
				,{"PlUnitQty"	,ColAdjustRtPlUnitQty	,"int"		,"パレット入数"		,""		}
				,{"UnitName"	,ColAdjustRtUnitName		,"String"	,"商品単位"			,""		}
				,{"CtUnitName"	,ColAdjustRtCtUnitName	,"String"	,"カートン商品単位"	,""		}
				,{"CsUnitName"	,ColAdjustRtCsUnitName	,"String"	,"ケース商品単位"	,""		}
				,{"PlUnitName"	,ColAdjustRtPlUnitName	,"String"	,"パレット商品単位"	,""		}
				,{"Lot"			,ColAdjustRtLot			,"String"	,"調整元ロット"		,"key"	}
				,{"ExpDate"		,ColAdjustRtExpDate		,"Date"		,"調整元賞味期限"	,"key"	}
				,{"ActualDate"	,ColAdjustRtActualDate	,"Date"		,"調整元入荷日"		,""		}
				,{"AdjustQty"	,ColAdjustRtAdjustQty	,"int"		,"調整数"			,""		}
				,{"TgtDateMin"	,ColAdjustRtMinTgtDate	,"Date"		,"対象日最小"		,""		}
				,{"TgtDateMax"	,ColAdjustRtMaxTgtDate	,"Date"		,"対象日最大"		,""		}
				};
		
		Rt = B100_LanguageControl.RtControl(Rt); 
		return Rt;
	}
	
	private static Object[][] AdjustRt(String ClWh,String ClCd,String TgtDateStr,String TgtDateEnd,String SumMode,String TgtItemCd){
		//対象日終了一日進める
		TgtDateEnd = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtmTimestamp2(TgtDateEnd)[0], 1))[0];
		
		Object[][] RtAdjustRt	= RtAdjustRt();
		
		Object[][] Rt = new Object[0][RtAdjustRt.length];
		String sql = "select \n"
				+"(WW0016StockAdjust.ClCd)				as ClCd				,\n"		//荷主コード
				+"max(KM0030_CLIENTMST.CLName01)		as CLName			,\n"		//荷主名
				+"(WW0016StockAdjust.WhCd)				as WhCd             ,\n"		//倉庫コード
				+"max(KM0010_WHMST.WHName)				as ClWHName         ,\n"		//担当倉庫名
				+"(KM0030_CLIENTMST.ClGpCD)				as ClGpCD           ,\n"		//荷主グループCD
				+"max(KM0031_CLIENT_GROUP.ClGpName01)	as ClGpName         ,\n"		//グループ名
				+"(WW0016StockAdjust.ItemCd)			as ItemCd           ,\n"		//調整元商品CD
				+"max(KM0060_ITEMMST.ItemName01)		as ItemName01       ,\n"		//商品表記名
				+"max(KM0060_ITEMMST.ItemName02)		as ItemName02       ,\n"		//商品正式名
				+"max(KM0060_ITEMMST.ItemName03)		as ItemName03       ,\n"		//商品略名
				+"max(KM0061_ITEMMSTSUB.CtQty)			as CtUnitQty        ,\n"		//カートン入数
				+"max(KM0061_ITEMMSTSUB.CsQty)			as CsUnitQty        ,\n"		//ケース入数
				+"max(KM0061_ITEMMSTSUB.PlQty)			as PlUnitQty        ,\n"		//パレット入数
				+"max(KM0060_ITEMMST.UnitName)			as UnitName         ,\n"		//商品単位
				+"max(KM0061_ITEMMSTSUB.CtUnitName)		as CtUnitName       ,\n"		//カートン商品単位
				+"max(KM0061_ITEMMSTSUB.CsUnitName)		as CsUnitName       ,\n"		//ケース商品単位
				+"max(KM0061_ITEMMSTSUB.PlUnitName)		as PlUnitName       ,\n"		//パレット商品単位
				+"max(WW0016StockAdjust.Lot)			as Lot              ,\n"	 	//調整元ロット
				+"max(WW0016StockAdjust.ExpDate)		as ExpDate          ,\n"		//調整元賞味期限
				+"max(WW0016StockAdjust.ActualDate)		as ActualDate       ,\n"		//調整元入荷日
				+"sum(WW0016StockAdjust.AdjustQty)		as AdjustQty        ,\n"		//調整数
				+"min(WW0016StockAdjust.Adjustdate) 	as TgtDateMin 		,\n"		//対象日最小
				+"max(WW0016StockAdjust.Adjustdate) 	as TgtDateMax		 \n"		//対象日最大
				+ " from "+A00000_Main.MySqlDefaultSchemaWANKO+".WW0016StockAdjust \n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0030_CLIENTMST"
				+ " on("
				+ " WW0016StockAdjust.WhCd = KM0030_CLIENTMST.WHCD"
				+ " and WW0016StockAdjust.ClCd = KM0030_CLIENTMST.cl_cd"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0031_CLIENT_GROUP"
				+ " on("
				+ " KM0030_CLIENTMST.ClGpCD = KM0031_CLIENT_GROUP.ClGpCD"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST"
				+ " on("
				+ " WW0016StockAdjust.WhCd = KM0010_WHMST.WHCD"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0060_ITEMMST"
				+ " on("
				+ " KM0030_CLIENTMST.ClGpCD = KM0060_ITEMMST.ClGpCd"
				+ " and WW0016StockAdjust.ItemCd = KM0060_ITEMMST.ItemCd"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0061_ITEMMSTSUB \n"
				+ " on("
				+ " KM0060_ITEMMST.ClGpCd = KM0061_ITEMMSTSUB.ClGpCd"
				+ " and KM0060_ITEMMST.ItemCd = KM0061_ITEMMSTSUB.ItemCd"
				+ ")\n"
				+ " where WW0016StockAdjust.ClCd = ? \n"
				+ " and WW0016StockAdjust.WhCd = ? \n"
				+ " and WW0016StockAdjust.Adjustdate >= ?\n"
				+ " and WW0016StockAdjust.Adjustdate < ?\n"
				;
		
		if(!"".equals(TgtItemCd)) {
			sql = sql + " and WW0016StockAdjust.ItemCd = ? \n";
		}
		
		if("Lot".equals(SumMode)) {
			sql = sql + " group by WW0016StockAdjust.ClCd,WW0016StockAdjust.WhCd,KM0030_CLIENTMST.ClGpCD,WW0016StockAdjust.ItemCd,WW0016StockAdjust.ExpDate,WW0016StockAdjust.Lot \n";
			sql = sql + " order by WW0016StockAdjust.ClCd,WW0016StockAdjust.WhCd,KM0030_CLIENTMST.ClGpCD,WW0016StockAdjust.ItemCd,WW0016StockAdjust.ExpDate,WW0016StockAdjust.Lot \n";
		}else {
			sql = sql + " group by WW0016StockAdjust.ClCd,WW0016StockAdjust.WhCd,KM0030_CLIENTMST.ClGpCD,WW0016StockAdjust.ItemCd \n";
			sql = sql + " order by WW0016StockAdjust.ClCd,WW0016StockAdjust.WhCd,KM0030_CLIENTMST.ClGpCD,WW0016StockAdjust.ItemCd \n";
		}
		
		//System.out.println(sql);
		A100_DbConnect.DB_CONN("NYANKO");
		ResultSet rset01 = null;
		PreparedStatement stmt01 = null;
		try {
			stmt01 = A100_DbConnect.conn.prepareStatement(sql);
			stmt01.setString(1, ""+ClCd+"");
			stmt01.setString(2, ""+ClWh+"");
			stmt01.setString(3, ""+TgtDateStr+"");
			stmt01.setString(4, ""+TgtDateEnd+"");
			if(!"".equals(TgtItemCd)) {
				stmt01.setString(5, ""+TgtItemCd+"");
			}
			rset01 = stmt01.executeQuery();
			
			Rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtAdjustRt);
			
			if("Lot".equals(SumMode)) {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColAdjustRtActualDate]	= "";
				}
			}else {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColAdjustRtLot]			= "";
					Rt[i][ColAdjustRtExpDate]	= "";
					Rt[i][ColAdjustRtActualDate]	= "";
				}
			}
			
			if(rset01!=null){rset01.close();}
			if(stmt01!=null){stmt01.close();}
		}catch (SQLException e) {
			e.printStackTrace();
		}finally{
			try {
				if(rset01!=null){rset01.close();}
				if(stmt01!=null){stmt01.close();}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		A100_DbConnect.close();
		return Rt;
	}
	
	//対象期間の入荷実績取得
	static final int ColArrivalMsRtClWh			=  0;	//担当倉庫
	static final int ColArrivalMsRtWHName		=  1;	//担当倉庫名
	static final int ColArrivalMsRtClCd			=  2;	//荷主CD
	static final int ColArrivalMsRtCLName01		=  3;	//ヘッダ荷主名
	static final int ColArrivalMsRtClGpCD		=  4;	//ヘッダ荷主グループCD
	static final int ColArrivalMsRtCLGpName01	=  5;	//ヘッダ荷主グループ標記名
	static final int ColArrivalMsRtItemCd		=  6;	//商品コード
	static final int ColArrivalMsRtClItemCd		=  7;	//荷主商品コード
	static final int ColArrivalMsRtJanCd			=  8;	//JanCd(バラ)
	static final int ColArrivalMsRtItemMdNo		=  9;	//商品型番
	static final int ColArrivalMsRtItemName		= 10;	//商品名
	static final int ColArrivalMsRtLot			= 11;	//ロット
	static final int ColArrivalMsRtExpDate		= 12;	//消費期限
	static final int ColArrivalMsRtActualQty		= 13;	//実績数
	static final int ColArrivalMsRtActualDate	= 14;	//入荷日
	static final int ColArrivalMsRtCtUnitQty		= 15;	//カートン入数
	static final int ColArrivalMsRtCsUnitQty		= 16;	//ケース入数
	static final int ColArrivalMsRtPlUnitQty		= 17;	//パレット入数
	static final int ColArrivalMsRtUnitName		= 18;	//商品単位
	static final int ColArrivalMsRtCtUnitName	= 19;	//カートン商品単位
	static final int ColArrivalMsRtCsUnitName	= 20;	//ケース商品単位
	static final int ColArrivalMsRtPlUnitName	= 21;	//パレット商品単位
	static final int ColArrivalMsRtMinTgtDate	= 22;	//対象日最小
	static final int ColArrivalMsRtMaxTgtDate	= 23;	//対象日最大
	
	private static Object[][] RtArrivalMsRt(){
		Object[][] Rt = {
				 {"ClWh"		,ColArrivalMsRtClWh			,"String"	,"担当倉庫"					,"key"	}
				,{"WHName"		,ColArrivalMsRtWHName		,"String"	,"担当倉庫名"				,""		}
				,{"ClCd"		,ColArrivalMsRtClCd			,"String"	,"荷主CD"					,"key"	}
				,{"CLName01"	,ColArrivalMsRtCLName01		,"String"	,"ヘッダ荷主名"				,""		}
				,{"ClGpCD"		,ColArrivalMsRtClGpCD		,"String"	,"ヘッダ荷主グループCD"		,"key"	}
				,{"CLGpName01"	,ColArrivalMsRtCLGpName01	,"String"	,"ヘッダ荷主グループ名"		,""		}
				,{"ItemCd"		,ColArrivalMsRtItemCd		,"String"	,"商品コード"				,"key"	}
				,{"ClItemCd"	,ColArrivalMsRtClItemCd		,"String"	,"荷主商品コード"			,""		}
				,{"JanCd"		,ColArrivalMsRtJanCd			,"String"	,"JanCd(バラ)"				,""		}
				,{"ItemMdNo"	,ColArrivalMsRtItemMdNo		,"String"	,"商品型番"					,""		}
				,{"ItemName"	,ColArrivalMsRtItemName		,"String"	,"商品名"					,""		}
				,{"Lot"			,ColArrivalMsRtLot			,"String"	,"ロット"					,"key"	}
				,{"ExpDate"		,ColArrivalMsRtExpDate		,"Date"		,"消費期限"					,"key"	}
				,{"ActualQty"	,ColArrivalMsRtActualQty		,"int"		,"実績数"					,""		}
				,{"ActualDate"	,ColArrivalMsRtActualDate	,"Date"		,"入荷日"					,""		}
				,{"CtUnitQty"	,ColArrivalMsRtCtUnitQty		,"int"		,"カートン入数"				,""		}
				,{"CsUnitQty"	,ColArrivalMsRtCsUnitQty		,"int"		,"ケース入数"				,""		}
				,{"PlUnitQty"	,ColArrivalMsRtPlUnitQty		,"int"		,"パレット入数"				,""		}
				,{"UnitName"	,ColArrivalMsRtUnitName		,"String"	,"商品単位"					,""		}
				,{"CtUnitName"	,ColArrivalMsRtCtUnitName	,"String"	,"カートン商品単位"			,""		}
				,{"CsUnitName"	,ColArrivalMsRtCsUnitName	,"String"	,"ケース商品単位"			,""		}
				,{"PlUnitName"	,ColArrivalMsRtPlUnitName	,"String"	,"パレット商品単位"			,""		}
				,{"TgtDateMin"	,ColArrivalMsRtMinTgtDate	,"Date"		,"対象日最小"				,""		}
				,{"TgtDateMax"	,ColArrivalMsRtMaxTgtDate	,"Date"		,"対象日最大"				,""		}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	private static Object[][] ArrivalMsRt(String ClWh,String ClCd,String TgtDateStr,String TgtDateEnd,String SumMode,String TgtItemCd){
		//対象日終了一日進める
		TgtDateEnd = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtmTimestamp2(TgtDateEnd)[0], 1))[0];
		 Object[][] RtArrivalMsRt	= RtArrivalMsRt();
		
		Object[][] Rt = new Object[0][RtArrivalMsRt.length];
		
		String sql = "select \n"
				//ヘッダWW0012ArrivalHd由来
				+"(WW0012ArrivalHd.ClWh)			 	as	ClWh,\n"			//担当倉庫
				+"max(KM0010_WHMST.WHName)				as	WHName,\n"			//担当倉庫名
				+"(WW0012ArrivalHd.ClCd)				as	ClCd,\n"			//荷主CD
				+"max(KM0030_CLIENTMST.CLName01)		as	CLName01,\n"		//ヘッダ荷主名
				+"(KM0030_CLIENTMST.ClGpCD)				as	ClGpCD,\n"			//ヘッダ荷主グループCD
				+"max(KM0031_CLIENT_GROUP.CLGpName01)	as	CLGpName01,\n"		//ヘッダ荷主グループ標記名
				//明細WW0013ArrivalMs由来
				+"(WW0013ArrivalMs.ItemCd)				as	ItemCd,\n"			//商品コード
				+"max(WW0013ArrivalMs.ClItemCd)			as	ClItemCd,\n"		//荷主商品コード
				+"max(WW0013ArrivalMs.JanCd)			as	JanCd,\n"			//JanCd(バラ)
				+"max(WW0013ArrivalMs.ItemMdNo)			as	ItemMdNo,\n"		//商品型番
				+"max(WW0013ArrivalMs.ItemName)			as	ItemName,\n"		//商品名
				+"max(WW0013ArrivalMs.Lot)				as	Lot,\n"				//ロット
				+"max(WW0013ArrivalMs.ExpDate)			as	ExpDate,\n"			//消費期限
				+"sum(WW0013ArrivalMs.ActualQty)		as	ActualQty,\n"		//実績数
				+"max(WW0013ArrivalMs.ActualDate)		as	ActualDate,\n"		//入荷日
				+"max(KM0061_ITEMMSTSUB.CtQty)			as 	CtUnitQty,\n"		//カートン入数
				+"max(KM0061_ITEMMSTSUB.CsQty)			as 	CsUnitQty,\n"		//ケース入数
				+"max(KM0061_ITEMMSTSUB.PlQty)			as 	PlUnitQty,\n"		//パレット入数
				+"max(KM0060_ITEMMST.UnitName)			as 	UnitName,\n"		//商品単位
				+"max(KM0061_ITEMMSTSUB.CtUnitName)		as 	CtUnitName,\n"		//カートン商品単位
				+"max(KM0061_ITEMMSTSUB.CsUnitName)		as 	CsUnitName,\n"		//ケース商品単位
				+"max(KM0061_ITEMMSTSUB.PlUnitName)		as 	PlUnitName,\n"		//パレット商品単位
				+"min(WW0012ArrivalHd.ActualDate) 		as TgtDateMin ,\n"		//対象日最小
				+"max(WW0012ArrivalHd.ActualDate) 		as TgtDateMax  \n"		//対象日最大
				
				+ " from "+A00000_Main.MySqlDefaultSchemaWANKO+".WW0012ArrivalHd \n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaWANKO+".WW0013ArrivalMs \n"
				+ " on( WW0012ArrivalHd.ClWh = WW0013ArrivalMs.ClWh"
				+ " and WW0012ArrivalHd.ClCd = WW0013ArrivalMs.ClCd"
				+ " and WW0012ArrivalHd.ArrNo = WW0013ArrivalMs.ArrNo"
				+ " and WW0012ArrivalHd.ArrCount = WW0013ArrivalMs.ArrCount"
				+ ")\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST"
				+ " on("
				+ " WW0012ArrivalHd.ClWh = KM0010_WHMST.WHCD"
				+ ")\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0030_CLIENTMST"
				+ " on("
				+ " WW0012ArrivalHd.ClWh = KM0030_CLIENTMST.WHCD"
				+ " and WW0012ArrivalHd.ClCd = KM0030_CLIENTMST.cl_cd"
				+ ")\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0031_CLIENT_GROUP"
				+ " on("
				+ " KM0030_CLIENTMST.ClGpCd = KM0031_CLIENT_GROUP.ClGpCD"
				+ ")\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0060_ITEMMST"
				+ " on("
				+ " KM0030_CLIENTMST.ClGpCD = KM0060_ITEMMST.ClGpCd"
				+ " and WW0013ArrivalMs.ItemCd = KM0060_ITEMMST.ItemCd"
				+ ")\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0061_ITEMMSTSUB \n"
				+ " on("
				+ " KM0060_ITEMMST.ClGpCd = KM0061_ITEMMSTSUB.ClGpCd"
				+ " and KM0060_ITEMMST.ItemCd = KM0061_ITEMMSTSUB.ItemCd"
				+ ")\n"
				+" where WW0012ArrivalHd.ClCd = ? \n"
				+" and WW0012ArrivalHd.ClWh = ? \n"
				+" and WW0012ArrivalHd.ActualDate >= ? \n"
				+" and WW0012ArrivalHd.ActualDate < ? \n"
				;
		if(!"".equals(TgtItemCd)) {
			sql = sql + " and WW0013ArrivalMs.ItemCd = ? \n";
		}
		if("Lot".equals(SumMode)) {
			sql = sql + " group by WW0012ArrivalHd.ClCd,WW0012ArrivalHd.ClWh,KM0030_CLIENTMST.ClGpCD,WW0013ArrivalMs.ItemCd,WW0013ArrivalMs.ExpDate,WW0013ArrivalMs.Lot \n";
			sql = sql + " order by WW0012ArrivalHd.ClCd,WW0012ArrivalHd.ClWh,KM0030_CLIENTMST.ClGpCD,WW0013ArrivalMs.ItemCd,WW0013ArrivalMs.ExpDate,WW0013ArrivalMs.Lot \n";
		}else {
			sql = sql + " group by WW0012ArrivalHd.ClCd,WW0012ArrivalHd.ClWh,KM0030_CLIENTMST.ClGpCD,WW0013ArrivalMs.ItemCd \n";
			sql = sql + " order by WW0012ArrivalHd.ClCd,WW0012ArrivalHd.ClWh,KM0030_CLIENTMST.ClGpCD,WW0013ArrivalMs.ItemCd \n";
		}
		//System.out.println(sql);
		A100_DbConnect.DB_CONN("WANKO");
		ResultSet rset01 = null;
		PreparedStatement stmt01 = null;
		try {
			stmt01 = A100_DbConnect.conn.prepareStatement(sql);
			stmt01.setString(1, ""+ClCd+"");
			stmt01.setString(2, ""+ClWh+"");
			stmt01.setString(3, ""+TgtDateStr+"");
			stmt01.setString(4, ""+TgtDateEnd+"");
			if(!"".equals(TgtItemCd)) {
				stmt01.setString(5, ""+TgtItemCd+"");
			}
			rset01 = stmt01.executeQuery();
			
			Rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtArrivalMsRt);
			
			if("Lot".equals(SumMode)) {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColArrivalMsRtActualDate]	= "";
				}
			}else {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColArrivalMsRtLot]			= "";
					Rt[i][ColArrivalMsRtExpDate]		= "";
					Rt[i][ColArrivalMsRtActualDate]	= "";
				}
			}
			
			if(rset01!=null){rset01.close();}
			if(stmt01!=null){stmt01.close();}
		}catch (SQLException e) {
			e.printStackTrace();
		}finally{
			try {
				if(rset01!=null){rset01.close();}
				if(stmt01!=null){stmt01.close();}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		A100_DbConnect.close();
		
		return Rt;
	}
	
	static final int ColShipPlovisionRtcl_cd				=  0;	//荷主コード
	static final int ColShipPlovisionRtInvoiceWHCD		=  1;	//倉庫コード
	static final int ColShipPlovisionRtClGpCD			=  2;	//荷主グループCD
	static final int ColShipPlovisionRtCLGpName01		=  3;	//荷主グループ標記名
	static final int ColShipPlovisionRtShipItemCd		=  4;	//商品コード
	static final int ColShipPlovisionRtItemName			=  5;	//商品名
	static final int ColShipPlovisionRtShipLot			=  6;	//ロット
	static final int ColShipPlovisionRtShipExpdate		=  7;	//消費期限
	static final int ColShipPlovisionRtShipActualDate	=  8;	//入荷実績日
	static final int ColShipPlovisionRtShipQty			=  9;	//引当数量
	static final int ColShipPlovisionRtCtQty				= 10;	//カートン入数
	static final int ColShipPlovisionRtCsQty				= 11;	//ケース入数
	static final int ColShipPlovisionRtPlQty				= 12;	//パレット入数
	static final int ColShipPlovisionRtJanCd				= 13;	//JANCD
	static final int ColShipPlovisionRtCtUnitName		= 14;	//カートン商品単位
	static final int ColShipPlovisionRtCsUnitName		= 15;	//ケース商品単位
	static final int ColShipPlovisionRtPlUnitName		= 16;	//パレット商品単位
	static final int ColShipPlovisionRtMinTgtDate		= 17;	//対象日最小
	static final int ColShipPlovisionRtMaxTgtDate		= 18;	//対象日最大
	
	private static Object[][] RtShipPlovisionRt(){
		Object[][] Rt = {
				 {"cl_cd"			,ColShipPlovisionRtcl_cd				,"String"	,"荷主コード"			,"key"	}
				,{"InvoiceWHCD"		,ColShipPlovisionRtInvoiceWHCD		,"String"	,"倉庫コード"			,"key"	}
				,{"ClGpCD"			,ColShipPlovisionRtClGpCD			,"String"	,"荷主グループCD"		,"key"	}
				,{"CLGpName01"		,ColShipPlovisionRtCLGpName01		,"String"	,"荷主グループ標記名"	,""		}
				,{"ShipItemCd"		,ColShipPlovisionRtShipItemCd		,"String"	,"商品コード"			,"key"	}
				,{"ItemName"		,ColShipPlovisionRtItemName			,"String"	,"商品名"				,""		}
				,{"ShipLot"			,ColShipPlovisionRtShipLot			,"String"	,"ロット"				,"key"	}
				,{"ShipExpdate"		,ColShipPlovisionRtShipExpdate		,"Date"		,"消費期限"				,"key"	}
				,{"ShipActualDate"	,ColShipPlovisionRtShipActualDate	,"Date"		,"入荷実績日"			,""		}
				,{"ShipQty"			,ColShipPlovisionRtShipQty			,"int"		,"引当数量"				,""		}
				,{"CtQty"			,ColShipPlovisionRtCtQty				,"String"	,"カートン入数"			,""		}
				,{"CsQty"			,ColShipPlovisionRtCsQty				,"int"		,"ケース入数"			,""		}
				,{"PlQty"			,ColShipPlovisionRtPlQty				,"int"		,"パレット入数"			,""		}
				,{"JanCd"			,ColShipPlovisionRtJanCd				,"String"	,"JANCD"				,""		}
				,{"CtUnitName"		,ColShipPlovisionRtCtUnitName		,"String"	,"カートン商品単位"		,""		}
				,{"CsUnitName"		,ColShipPlovisionRtCsUnitName		,"String"	,"ケース商品単位"		,""		}
				,{"PlUnitName"		,ColShipPlovisionRtPlUnitName		,"String"	,"パレット商品単位"		,""		}
				,{"TgtDateMin"		,ColShipPlovisionRtMinTgtDate		,"Date"		,"対象日最小"			,""		}
				,{"TgtDateMax"		,ColShipPlovisionRtMaxTgtDate		,"Date"		,"対象日最大"			,""		}
				};
		
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	
	private static Object[][] ShipPlovisionRt(String ClWh,String ClCd,String TgtDateStr,String TgtDateEnd,String SumMode,String TgtItemCd){
		//対象日終了一日進める
		TgtDateEnd = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtmTimestamp2(TgtDateEnd)[0], 1))[0];
		Object[][] RtShipPlovisionRt	= RtShipPlovisionRt();
		Object[][] Rt = new Object[0][RtShipPlovisionRt.length];
		 
		String sql = "select \n"
					+"(WW0020ShipPlovision.cl_cd) as cl_cd,\n"						//荷主コード
					+"(WW0020ShipPlovision.InvoiceWHCD) as InvoiceWHCD,\n"			//倉庫コード
					+"(KM0030_CLIENTMST.ClGpCD)				as	ClGpCD,\n"			//ヘッダ荷主グループCD
					+"max(KM0031_CLIENT_GROUP.CLGpName01)	as	CLGpName01,\n"		//ヘッダ荷主グループ標記名
					+"(WW0020ShipPlovision.ShipItemCd) as ShipItemCd,\n"			//商品コード
					+"max(KM0060_ITEMMST.ItemName01)			as	ItemName,\n"	//商品名
					+"max(WW0020ShipPlovision.ShipLot) as ShipLot,\n"				//ロット
					+"max(WW0020ShipPlovision.ShipExpdate) as ShipExpdate,\n"		//消費期限
					+"max(WW0020ShipPlovision.ShipActualDate) as ShipActualDate,\n"	//入荷実績日
					+"sum(WW0020ShipPlovision.ShipQty) as ShipQty,\n"				//引当数量
					
					+"max(KM0061_ITEMMSTSUB.CtQty) as CtQty,\n"						//カートン入数
					+"max(KM0061_ITEMMSTSUB.CsQty) as CsQty,\n"						//ケース入数
					+"max(KM0061_ITEMMSTSUB.PlQty) as PlQty,\n"						//パレット入数
					+"max(KM0060_ITEMMST.JanCd) as JanCd,\n"						//JANCD
					+"max(KM0061_ITEMMSTSUB.CtUnitName) as CtUnitName,\n"			//カートン商品単位
					+"max(KM0061_ITEMMSTSUB.CsUnitName) as CsUnitName,\n"			//ケース商品単位
					+"max(KM0061_ITEMMSTSUB.PlUnitName) as PlUnitName,\n"			//パレット商品単位
					+"min(KT0010_OKURI_HD.WmsShipDate)  as TgtDateMin ,\n"			//対象日最小
					+"max(KT0010_OKURI_HD.WmsShipDate)  as TgtDateMax  \n"			//対象日最大
					
					+" from "+A00000_Main.MySqlDefaultSchemaWANKO+".WW0020ShipPlovision \n"
					
					+" left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT0010_OKURI_HD \n"
					+" on(WW0020ShipPlovision.cl_cd = KT0010_OKURI_HD.cl_cd"
					+" and WW0020ShipPlovision.InvoiceWHCD = KT0010_OKURI_HD.InvoiceWHCD"
					+" and WW0020ShipPlovision.OkuriNo = KT0010_OKURI_HD.OkuriNo"
					+")\n"
					
					+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0030_CLIENTMST"
					+ " on("
					+ " WW0020ShipPlovision.InvoiceWHCD = KM0030_CLIENTMST.WHCD"
					+ " and WW0020ShipPlovision.cl_cd = KM0030_CLIENTMST.cl_cd"
					+ ")\n"
					
					+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0031_CLIENT_GROUP"
					+ " on("
					+ " KM0030_CLIENTMST.ClGpCd = KM0031_CLIENT_GROUP.ClGpCD"
					+ ")\n"
					
					+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0060_ITEMMST"
					+ " on("
					+ " KM0030_CLIENTMST.ClGpCd = KM0060_ITEMMST.ClGpCD"
					+ " and WW0020ShipPlovision.ShipItemCd = KM0060_ITEMMST.ItemCd"
					+ ")\n"
					
					+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0061_ITEMMSTSUB"
					+ " on("
					+ " KM0060_ITEMMST.ClGpCd = KM0061_ITEMMSTSUB.ClGpCd"
					+ " and  WW0020ShipPlovision.ShipItemCd = KM0061_ITEMMSTSUB.ItemCd"
					+ ")\n"
					
					+" where WW0020ShipPlovision.FixFg = 1 \n"
					+" and WW0020ShipPlovision.cl_cd = ? \n"
					+" and WW0020ShipPlovision.InvoiceWHCD = ? \n"
					+" and KT0010_OKURI_HD.WmsShipDate >= ? \n"
					+" and KT0010_OKURI_HD.WmsShipDate < ? \n"
					;
		if(!"".equals(TgtItemCd)) {
			sql = sql + " and WW0020ShipPlovision.ShipItemCd = ? \n";
		}
		if("Lot".equals(SumMode)) {
			sql = sql + " group by WW0020ShipPlovision.cl_cd,WW0020ShipPlovision.InvoiceWHCD,KM0030_CLIENTMST.ClGpCD,WW0020ShipPlovision.ShipItemCd,WW0020ShipPlovision.ShipExpdate,WW0020ShipPlovision.ShipLot \n";
			sql = sql + " order by WW0020ShipPlovision.cl_cd,WW0020ShipPlovision.InvoiceWHCD,KM0030_CLIENTMST.ClGpCD,WW0020ShipPlovision.ShipItemCd,WW0020ShipPlovision.ShipExpdate,WW0020ShipPlovision.ShipLot \n";
		}else {
			sql = sql + " group by WW0020ShipPlovision.cl_cd,WW0020ShipPlovision.InvoiceWHCD,KM0030_CLIENTMST.ClGpCD,WW0020ShipPlovision.ShipItemCd \n";
			sql = sql + " order by WW0020ShipPlovision.cl_cd,WW0020ShipPlovision.InvoiceWHCD,KM0030_CLIENTMST.ClGpCD,WW0020ShipPlovision.ShipItemCd \n";
		}
		
		//System.out.println(sql);
		A100_DbConnect.DB_CONN("WANKO");
		ResultSet rset01 = null;
		PreparedStatement stmt01 = null;
		try {
			stmt01 = A100_DbConnect.conn.prepareStatement(sql);
			stmt01.setString(1, ""+ClCd+"");
			stmt01.setString(2, ""+ClWh+"");
			stmt01.setString(3, ""+TgtDateStr+"");
			stmt01.setString(4, ""+TgtDateEnd+"");
			if(!"".equals(TgtItemCd)) {
				stmt01.setString(5, ""+TgtItemCd+"");
			}
			rset01 = stmt01.executeQuery();
			
			Rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtShipPlovisionRt);
			if("Lot".equals(SumMode)) {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColShipPlovisionRtShipActualDate]	= "";
				}
			}else {
				for(int i=0;i<Rt.length;i++) {
					Rt[i][ColShipPlovisionRtShipLot]			= "";
					Rt[i][ColShipPlovisionRtShipExpdate]		= "";
					Rt[i][ColShipPlovisionRtShipActualDate]	= "";
				}
			}
			
			if(rset01!=null){rset01.close();}
			if(stmt01!=null){stmt01.close();}
		}catch (SQLException e) {
			e.printStackTrace();
		}finally{
			try {
				if(rset01!=null){rset01.close();}
				if(stmt01!=null){stmt01.close();}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		A100_DbConnect.close();
		return Rt;
	}
	
	
	
}