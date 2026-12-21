import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT100_Stock_30_Inventory{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static final int ColFg				=  0;	//Fg
	static final int ColLoc			=  1;	//ロケ
	static final int ColLocName		=  2;	//ロケ名
	static final int ColItemCd			=  3;	//商品CD
	static final int ColItemName		=  4;	//商品名
	static final int ColLot			=  5;	//ロット
	static final int ColExpDate		=  6;	//賞味期限
	static final int ColActualDate	=  7;	//入荷日
	static final int ColBefoureQty	=  8;	//調整前在庫
	static final int ColAfterQty		=  9;	//調整後在庫
	static final int ColAdjustQty		= 10;	//棚卸調整数
	static final int ColMsg			= 11;	//調整コメント
	static final int ColWhCd			= 12;	//倉庫コード
	static final int ColClCd			= 13;	//荷主コード
	static final int ColShipPlanQty	= 14;	//引当済総数
	
	static final int ColInventoryDataWhCd		=  0;	//倉庫コード
	static final int ColInventoryDataClCd		=  1;	//荷主コード
	static final int ColInventoryDataLoc			=  2;	//ロケ
	static final int ColInventoryDataItemCD		=  3;	//商品CD
	static final int ColInventoryDataLot			=  4;	//ロット
	static final int ColInventoryDataExpDate		=  5;	//賞味期限
	static final int ColInventoryDataActualDate	=  6;	//入荷日
	static final int ColInventoryDataAfterQty	=  7;	//調整後在庫
	static final int ColInventoryDataMsg			=  8;	//調整コメント
	
	static final int ColMsEntryLoc			= 0;
	static final int ColMsEntryLocName		= 1;
	static final int ColMsEntryItemCd			= 2;
	static final int ColMsEntryItemName		= 3;
	static final int ColMsEntryLot			= 4;
	static final int ColMsEntryExpDate		= 5;
	static final int ColMsEntryActualDate	= 6;
	static final int ColMsEntryBefoureQty	= 7;
	static final int ColMsEntryAfterQty		= 8;
	static final int ColMsEntryAdjustQty		= 9;
	static final int ColMsEntryMsg			=10;
	
	static String InventoryTgtLoc;
	static boolean InventoryStandby;
	static boolean AfterStockZeroSet;
	
	public static Object[][] RtStockInventory(){
		Object[][] RtStockRt	= T100_StockRt.RtStockRt();
		
		Object[][] Rt	= {
						 {"Fg"			,ColFg				,"boolean"	,"Fg"												,""		}
						,{"Loc"			,ColLoc			,"String"	,(String)RtStockRt[T100_StockRt.ColLoc][3]			,"Key"	}
						,{"LocName"		,ColLocName		,"String"	,(String)RtStockRt[T100_StockRt.ColLocName][3]		,""		}
						,{"ItemCd"		,ColItemCd			,"String"	,(String)RtStockRt[T100_StockRt.ColItemCd][3]		,"Key"	}
						,{"ItemName"	,ColItemName		,"String"	,(String)RtStockRt[T100_StockRt.ColItemName][3]	,""		}
						,{"Lot"			,ColLot			,"String"	,(String)RtStockRt[T100_StockRt.ColLot][3]			,"Key"	}
						,{"ExpDate"		,ColExpDate		,"String"	,(String)RtStockRt[T100_StockRt.ColExpdate][3]		,"Key"	}
						,{"ActualDate"	,ColActualDate	,"String"	,(String)RtStockRt[T100_StockRt.ColActualDate][3]	,"Key"	}
						,{"BefoureQty"	,ColBefoureQty	,"int"		,"調整前在庫"										,""		}
						,{"AfterQty"	,ColAfterQty		,"int"		,"調整後在庫"										,""		}
						,{"AdjustQty"	,ColAdjustQty		,"int"		,"棚卸調整数"										,""		}
						,{"Msg"			,ColMsg			,"String"	,"調整コメント"										,""		}
						,{"WhCd"		,ColWhCd			,"String"	,(String)RtStockRt[T100_StockRt.ColWhCd][3]		,""		}
						,{"ClCd"		,ColClCd			,"String"	,(String)RtStockRt[T100_StockRt.ColClCd][3]		,""		}
						,{"ShipPlanQty"	,ColShipPlanQty	,"String"	,"引当済数"											,""		}
						};
		return Rt;
	}
	public static Object[][] DefinitionRt(){ 
		Object[][] Definition = { 
				 {"String"		,null	,"Exact"			,ColInventoryDataWhCd		,B100_DefaultVariable.SearchClGpList	,"倉庫コード"	,""		}
				,{"String"		,null	,"Exact"			,ColInventoryDataClCd		,B100_DefaultVariable.SearchClGpList	,"荷主コード"	,""		}
				,{"String"		,null	,"Exact"			,ColInventoryDataLoc			,B100_DefaultVariable.SearchClGpList	,"ロケ"			,""		}
				,{"String"		,null	,"Exact"			,ColInventoryDataItemCD		,B100_DefaultVariable.SearchClGpList	,"商品CD"		,""		}
				,{"String"		,null	,"Exact"			,ColInventoryDataLot			,B100_DefaultVariable.SearchClGpList	,"ロット"		,""		}
				,{"String"		,null	,"Exact"			,ColInventoryDataExpDate		,B100_DefaultVariable.SearchClGpList	,"賞味期限"		,""		}
				,{"Date"		,null	,"Exact"			,ColInventoryDataActualDate	,B100_DefaultVariable.SearchClGpList	,"入荷日"		,""		}
				,{"int"			,null	,"Exact"			,ColInventoryDataAfterQty	,B100_DefaultVariable.SearchClGpList	,"調整後在庫"	,""		}
				,{"String"		,null	,"Exact"			,ColInventoryDataMsg			,B100_DefaultVariable.SearchClGpList	,"調整コメント"	,""		}
				}; 
		
		Definition = B100_LanguageControl.DefinitionControl(Definition); 
		
		return Definition; 
	}
	public static void StockInventory(int x,int y,Object[][] InventoryData,String TgtLoc) {
		//在庫棚卸
		//棚卸データを取り込んで在庫洗い替えを実施
		//※対象に引当中在庫がある場合は棚卸拒否する
		
		Object[][] RtStockInventory	= RtStockInventory();
		InventoryTgtLoc 	= "";
		InventoryStandby	= false;
		AfterStockZeroSet	 = false;
		if(null==TgtLoc) {TgtLoc="";}
		
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		final JFrame main_fm 	= B100_FrameParts.FrameCreate(x,y,1200,770,"Corgi00在庫棚卸　WT100_Stock_30_Inventory","ZK");
		JLabel userinfo 		= B100_FrameParts.UserInfo();
		JButton exit_btn 		= B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00在庫棚卸.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,100,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,100,20,"棚卸対象",11,0);
		PN_Search.add(PN_SearchLabel);
		
		JLabel LB_TgtWhCd		= B100_FrameParts.JLabelSet(			  0, 25,100,20,"対象倉庫:"	,11,1);
		JLabel LB_TgtClCd		= B100_FrameParts.JLabelSet(			  0, 50,100,20,"対象荷主:"	,11,1);
		JLabel LB_TgtLoc		= B100_FrameParts.JLabelSet(			  0, 75,100,20,"対象ロケ:"	,11,1);
		
		final JComboBox TB_TgtWhCd	= B100_FrameParts.JComboBoxSet(	100, 25,250,20,B100_DefaultVariable.SearchWhList[0],11);		//倉庫コード
		final JComboBox TB_TgtClCd	= B100_FrameParts.JComboBoxSet(	100, 50,250,20,B100_DefaultVariable.SearchClList[0],11);		//荷主コード
		final JTextField TB_TgtLoc	= B100_FrameParts.JTextFieldSet(	100, 75,100,20,TgtLoc	,11,0);									//対象ロケ
		
		JLabel LB2_TgtLoc		= B100_FrameParts.JLabelSet(			200, 25,100,20,B100_DefaultVariable.SearchPrefix	,11,0);
		
		//対象在庫検索ボタン
		JButton SearchBtn 		= B100_FrameParts.BtnSet(				400, 75,100,20,"対象在庫検索",10);
		PN_Search.add(SearchBtn);
		
		//棚卸情報明細行がない在庫ゼロ
		JCheckBox NoMsStockZero	 = B100_FrameParts.JCheckBoxSet(550, 25, 600, 20, "対象データ行がない対象ロケ在庫は数量ゼロにする（チェックOFFで表示行のみ在庫更新）", 11);
		PN_Search.add(NoMsStockZero);
		
		//棚卸後在庫更新ボタン
		JLabel LB_AfterStockSetBtn		= B100_FrameParts.JLabelSet(	550, 50,300,20,"↓棚卸後在庫を現在値と一致又は数量ゼロに切り替えます"	,11,0);
		JButton AfterStockSetBtn 		= B100_FrameParts.BtnSet(		550, 75,100,20,"棚卸後在庫更新",9);
		PN_Search.add(LB_AfterStockSetBtn);
		PN_Search.add(AfterStockSetBtn);
		
		TB_TgtWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		TB_TgtClCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClList[1],A00000_Main.ClCd,true));
		
		TB_TgtWhCd.setEnabled(false);
		TB_TgtClCd.setEnabled(false);
		
		PN_Search.add(LB_TgtWhCd);
		PN_Search.add(LB_TgtClCd);
		PN_Search.add(LB_TgtLoc);
		
		PN_Search.add(TB_TgtWhCd);
		PN_Search.add(TB_TgtClCd);
		PN_Search.add(TB_TgtLoc);	
		
		PN_Search.add(LB2_TgtLoc);
		
		main_fm.add(PN_Search);
		
		String[] columnNames01 = new String[RtStockInventory.length];
		for(int i=0;i<RtStockInventory.length;i++) {
			columnNames01[i]	= (String)RtStockInventory[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;

		final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01(columnNames01,0);
		
		final JTable tb01 = new JTable(MainFmTableModel);
		tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb01.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn(ColFg);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//Fg
		
		column = columnModel01.getColumn(ColLoc);			column.setPreferredWidth(150*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//ロケ
		column = columnModel01.getColumn(ColLocName);		column.setPreferredWidth(150*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//ロケ名
		column = columnModel01.getColumn(ColItemCd);		column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//商品CD
		column = columnModel01.getColumn(ColItemName);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//商品名
		column = columnModel01.getColumn(ColLot);			column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//ロット
		column = columnModel01.getColumn(ColExpDate);		column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//賞味期限
		column = columnModel01.getColumn(ColActualDate);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//入荷日
		column = columnModel01.getColumn(ColBefoureQty);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	//調整前在庫
		column = columnModel01.getColumn(ColAfterQty);		column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	//調整後在庫
		column = columnModel01.getColumn(ColAdjustQty);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	//棚卸調整数
		column = columnModel01.getColumn(ColMsg);			column.setPreferredWidth(250*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//調整コメント
		column = columnModel01.getColumn(ColWhCd);			column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//倉庫CD
		column = columnModel01.getColumn(ColClCd);			column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//荷主CD
		column = columnModel01.getColumn(ColShipPlanQty);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	//引当済数
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,150,1160,400,tb01);
		main_fm.add(scpn01);

		//棚卸情報メンテナンスパネル
		JPanel PN_Entry = B100_FrameParts.JPanelSet(10,560,1160,125,"White");
		JLabel PN_EntryLabel = B100_FrameParts.JLabelSet(0,0,300,20,"棚卸情報メンテナンス",11,0);
		PN_Entry.add(PN_EntryLabel);
		
		JLabel LB_Loc			= B100_FrameParts.JLabelSet(	  0, 25,100,20,(String)RtStockInventory[ColLoc][3]			+":"	,11,1);		//ロケ
		JLabel LB_ItemCd		= B100_FrameParts.JLabelSet(	  0, 50,100,20,(String)RtStockInventory[ColItemCd][3]		+":"	,11,1);		//商品CD
		JLabel LB_Lot			= B100_FrameParts.JLabelSet(	450, 25,100,20,(String)RtStockInventory[ColLot][3]			+":"	,11,1);		//ロット
		JLabel LB_ExpDate		= B100_FrameParts.JLabelSet(	450, 50,100,20,(String)RtStockInventory[ColExpDate][3]		+":"	,11,1);		//賞味期限
		JLabel LB_ActualDate	= B100_FrameParts.JLabelSet(	450, 75,100,20,(String)RtStockInventory[ColActualDate][3]	+":"	,11,1);		//入荷日
		
		JLabel LB_BefoureQty	= B100_FrameParts.JLabelSet(	  0,100, 70,20,(String)RtStockInventory[ColBefoureQty][3]	+":"	,11,1);		//調整前在庫
		JLabel LB_AfterQty		= B100_FrameParts.JLabelSet(	160,100, 70,20,(String)RtStockInventory[ColAfterQty][3]	+":"	,11,1);		//調整後在庫
		JLabel LB_AdjustQty		= B100_FrameParts.JLabelSet(	320,100, 70,20,(String)RtStockInventory[ColAdjustQty][3]	+":"	,11,1);		//棚卸調整数
		JLabel LB_Msg			= B100_FrameParts.JLabelSet(	460,100, 90,20,(String)RtStockInventory[ColMsg][3]			+":"	,11,1);		//調整コメント
		
		JLabel LB1 = B100_FrameParts.JLabelSet(	 140,100, 20,20,"⇒"	,11,2);	
		JLabel LB2 = B100_FrameParts.JLabelSet(	 300,100, 20,20,"="		,11,2);	
		
		final JTextField TB_Loc						= B100_FrameParts.JTextFieldSet(				100, 25,100,20,""	,11,0);		//ロケ
		final JTextField TB_LocName					= B100_FrameParts.JTextFieldSet(				200, 25,250,20,""	,11,0);		//ロケ名
		final JTextField TB_ItemCd					= B100_FrameParts.JTextFieldSet(				100, 50,100,20,""	,11,0);		//商品CD
		final JTextField TB_ItemName				= B100_FrameParts.JTextFieldSet(				200, 50,250,20,""	,11,0);		//商品名
		final JTextField TB_Lot						= B100_FrameParts.JTextFieldSet(				550, 25,100,20,""	,11,0);		//ロット
		final JFormattedTextField TB_ExpDate		= B100_FrameParts.JFormattedTextFieldSet(	550, 50, 70,20,B100_DefaultVariable.DefaultExpDate	,11,0,"YYYY/MM/DD");		//賞味期限
		final JFormattedTextField TB_ActualDate		= B100_FrameParts.JFormattedTextFieldSet(	550, 75, 70,20,""	,11,0,"YYYY/MM/DD");		//入荷日
		
		final JFormattedTextField TB_BefoureQty		= B100_FrameParts.JFormattedTextFieldSet(	 70,100, 70,20,""	,12,1,"#,###");		//調整前在庫
		final JFormattedTextField TB_AfterQty		= B100_FrameParts.JFormattedTextFieldSet(	230,100, 70,20,""	,12,1,"#,###");		//調整後在庫
		final JFormattedTextField TB_AdjustQty		= B100_FrameParts.JFormattedTextFieldSet(	390,100, 70,20,""	,12,1,"#,###");		//棚卸調整数
		final JTextField TB_Msg						= B100_FrameParts.JTextFieldSet(				550,100,300,20,""	,12,0);				//調整コメント
		
		TB_AfterQty.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_Msg.setBackground(B100_FrameParts.SelectColer("Entry"));
		
		final Object[] MsEntrySet = new Object[11];
		MsEntrySet[ColMsEntryLoc]			= TB_Loc;
		MsEntrySet[ColMsEntryLocName]		= TB_LocName;
		MsEntrySet[ColMsEntryItemCd]		= TB_ItemCd;
		MsEntrySet[ColMsEntryItemName]	= TB_ItemName;
		MsEntrySet[ColMsEntryLot]			= TB_Lot;
		MsEntrySet[ColMsEntryExpDate]		= TB_ExpDate;
		MsEntrySet[ColMsEntryActualDate]	= TB_ActualDate;
		MsEntrySet[ColMsEntryBefoureQty]	= TB_BefoureQty;
		MsEntrySet[ColMsEntryAfterQty]	= TB_AfterQty;
		MsEntrySet[ColMsEntryAdjustQty]	= TB_AdjustQty;
		MsEntrySet[ColMsEntryMsg]			= TB_Msg;
		
		MsEntryDefaultSet(MsEntrySet);
		
		//明細反映ボタン
		JButton MsEntryBtn = B100_FrameParts.BtnSet(	900,100,100,20,"明細反映",11);
		PN_Entry.add(MsEntryBtn);
		
		PN_Entry.add(LB_Loc);
		PN_Entry.add(LB_ItemCd);
		PN_Entry.add(LB_Lot);
		PN_Entry.add(LB_ExpDate);
		PN_Entry.add(LB_ActualDate);
		
		PN_Entry.add(LB_BefoureQty);
		PN_Entry.add(LB_AfterQty);
		PN_Entry.add(LB_AdjustQty);
		PN_Entry.add(LB_Msg);
		
		PN_Entry.add(LB1);
		PN_Entry.add(LB2);
		
		PN_Entry.add(TB_Loc);
		PN_Entry.add(TB_LocName);
		PN_Entry.add(TB_ItemCd);
		PN_Entry.add(TB_ItemName);
		PN_Entry.add(TB_Lot);
		PN_Entry.add(TB_ExpDate);
		PN_Entry.add(TB_ActualDate);
		
		PN_Entry.add(TB_BefoureQty);
		PN_Entry.add(TB_AfterQty);
		PN_Entry.add(TB_AdjustQty);
		PN_Entry.add(TB_Msg);
		
		main_fm.add(PN_Entry);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(				 10,695,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		//Excel出力ボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(				130,695,100,20,"Excel出力",11);
		main_fm.add(ExcelBtn);
		
		//棚卸データ取得ボタン
		JButton InventoryDataGetBtn = B100_FrameParts.BtnSet(	250,695,100,20,"棚卸データ取得",9);
		main_fm.add(InventoryDataGetBtn);
		
		//棚卸結果反映ボタン
		JButton InventoryKickBtn = B100_FrameParts.BtnSet(	   1060,695,100,20,"棚卸結果反映",11);
		main_fm.add(InventoryKickBtn);
		
		if(!"".equals(TgtLoc)) {
			String GetTgtWhCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_TgtWhCd.getSelectedIndex()]);
			String GetTgtClCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchClList[1][TB_TgtClCd.getSelectedIndex()]);
			String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
			
			Object[][] StockRt	= StockRt(GetTgtWhCd,GetTgtClCd,GetTgtLoc);
			boolean CheckFg = true;
			for(int i=0;i<StockRt.length;i++) {
				if(0!=(int)StockRt[i][T100_StockRt.ColShipPlanQty]) {
					CheckFg = false;
				}
			}
			if(CheckFg) {
				InventoryStandby		= true;
				AfterStockZeroSet	 	= false;
				main_fm.setVisible(false);
				main_fm.add(InventoryKickBtn);
			}else {
				InventoryStandby		= false;
				JOptionPane.showMessageDialog(null, "引当中在庫があるので棚卸による在庫更新はお断りします");
				main_fm.setVisible(false);
				main_fm.remove(InventoryKickBtn);
			}
		}
		
		if(null!=InventoryData && 0<InventoryData.length) {
			//棚卸結果データが展開されていたら展開
			String GetTgtWhCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_TgtWhCd.getSelectedIndex()]);
			String GetTgtClCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchClList[1][TB_TgtClCd.getSelectedIndex()]);
			String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
			
			InventoryTgtLoc	= TgtLoc;
			
			Object[][] DataCheck	= GetDataCheck(GetTgtWhCd,GetTgtClCd,InventoryData,GetTgtLoc);
			for(int i=0;i<DataCheck.length;i++) {
				MainFmTableModel.addRow(DataCheck[i]);
			}
			B100_TableControl.AddSortON(tb01,MainFmTableModel);
			//展開結果に引当済みあれば在庫更新お断り
			boolean KickFg = true;
			for(int i=0;i<DataCheck.length;i++) {
				if(0!=(int)DataCheck[i][ColShipPlanQty]) {
					 KickFg = false;
				}
			}
			if(KickFg) {
			}else {
				JOptionPane.showMessageDialog(null, "引当中在庫があるので棚卸による在庫更新はお断りします");
				main_fm.setVisible(false);
				main_fm.remove(InventoryKickBtn);
			}
		}
		RenewFg = true;
		main_fm.setVisible(true);
		
		//棚卸結果反映ボタン押下時の挙動
		InventoryKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					//現在在庫を再取得
					String GetTgtWhCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_TgtWhCd.getSelectedIndex()]);
					String GetTgtClCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchClList[1][TB_TgtClCd.getSelectedIndex()]);
					String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
					
					//現在の在庫を取得
					Object[][] StockRt	= StockRt(GetTgtWhCd,GetTgtClCd,GetTgtLoc);
					
					String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
					boolean KickFg = true;
					boolean ShipEntryUnFixErr = false;
					boolean ShipPlanQtyErr = false;
					boolean StockQtyErr = false;
					
					int RowCount = MainFmTableModel.getRowCount();
					
					ArrayList<Integer> StockUnHitRow = new ArrayList<Integer>();
					
					//明細メンテナンス中と思しきデータがあれば処理停止
					String GetLoc			= B100_TextControl.Trim(TB_Loc.getText());
					String GetLocName		= B100_TextControl.Trim(TB_LocName.getText());
					String GetItemCd		= B100_TextControl.Trim(TB_ItemCd.getText());
					String GetItemName		= B100_TextControl.Trim(TB_ItemName.getText());
					String GetLot			= B100_TextControl.Trim(TB_Lot.getText());
					String GetExpDate		= B100_TextControl.TextToDate(TB_ExpDate.getText());
					String GetActualDate	= B100_TextControl.TextToDate(TB_ActualDate.getText());
					
					int GetBefoureQty		= B100_TextControl.TextToInt(TB_BefoureQty.getText());
					int GetAfterQty			= B100_TextControl.TextToInt(TB_AfterQty.getText());
					int GetAdjustQty		= 0;
					String GetMsg			= B100_TextControl.Trim(TB_Msg.getText());
					
					if(!"".equals(GetLoc)||!"".equals(GetItemCd)) {
						boolean UnHitFg = true;
						for(int i=0;i<RowCount;i++) {
							String CheckFg			= ""+MainFmTableModel.getValueAt(i,ColFg);				//Fg
							String CheckLoc			= ""+MainFmTableModel.getValueAt(i,ColLoc);			//ロケ
							String CheckLocName		= ""+MainFmTableModel.getValueAt(i,ColLocName);		//ロケ名
							String CheckItemCd		= ""+MainFmTableModel.getValueAt(i,ColItemCd);			//商品CD
							String CheckItemName	= ""+MainFmTableModel.getValueAt(i,ColItemName);		//商品名
							String CheckLot			= ""+MainFmTableModel.getValueAt(i,ColLot);			//ロット
							String CheckExpDate		= ""+MainFmTableModel.getValueAt(i,ColExpDate);		//賞味期限
							String CheckActualDate	= ""+MainFmTableModel.getValueAt(i,ColActualDate);	//入荷日
							int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColBefoureQty));	//調整前在庫
							int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColAfterQty));		//調整後在庫
							int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColAdjustQty));	//棚卸調整数
							String CheckMsg			= ""+MainFmTableModel.getValueAt(i,ColMsg);			//調整コメント
							String CheckWhCd		= ""+MainFmTableModel.getValueAt(i,ColWhCd);			//倉庫コード
							String CheckClCd		= ""+MainFmTableModel.getValueAt(i,ColClCd);			//荷主コード
							
							if(CheckLoc.equals(GetLoc)
									&& CheckItemCd.equals(GetItemCd)
									&& CheckLot.equals(GetLot)
									&& CheckExpDate.equals(GetExpDate)
									&& CheckActualDate.equals(GetActualDate)
									) {
								UnHitFg = false;
								if(GetMsg.equals(CheckMsg)&&GetAfterQty==CheckAfterQty) {
									
								}else {
									ShipEntryUnFixErr	= true;
								}
								i=RowCount+1;
								
							}
						}
						if(UnHitFg) {
							ShipEntryUnFixErr	= true;
						}
					}
					//表示行に無い在庫をゼロにする場合、1件でも引き当て中在庫が居れば処理止める
					if(NoMsStockZero.isSelected()) {
						for(int i=0;i<StockRt.length;i++) {
							int GetShipPlanQty		= (int)StockRt[i][T100_StockRt.ColShipPlanQty];		//引当済総数
							if(0!=GetShipPlanQty) {
								KickFg = false;
								ShipPlanQtyErr = true;
							}	
						}
					}
					for(int i=0;i<StockRt.length;i++) {
						boolean UnHitFg = true;
						
						for(int i01=0;i01<RowCount;i01++) {
							String CheckFg			= ""+MainFmTableModel.getValueAt(i01,ColFg);			//Fg
							String CheckLoc			= ""+MainFmTableModel.getValueAt(i01,ColLoc);			//ロケ
							String CheckLocName		= ""+MainFmTableModel.getValueAt(i01,ColLocName);		//ロケ名
							String CheckItemCd		= ""+MainFmTableModel.getValueAt(i01,ColItemCd);		//商品CD
							String CheckItemName	= ""+MainFmTableModel.getValueAt(i01,ColItemName);		//商品名
							String CheckLot			= ""+MainFmTableModel.getValueAt(i01,ColLot);			//ロット
							String CheckExpDate		= ""+MainFmTableModel.getValueAt(i01,ColExpDate);		//賞味期限
							String CheckActualDate	= ""+MainFmTableModel.getValueAt(i01,ColActualDate);	//入荷日
							int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColBefoureQty));		//調整前在庫
							int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAfterQty));		//調整後在庫
							int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAdjustQty));		//棚卸調整数
							String CheckMsg			= ""+MainFmTableModel.getValueAt(i01,ColMsg);			//調整コメント
							String CheckWhCd		= ""+MainFmTableModel.getValueAt(i01,ColWhCd);			//倉庫コード
							String CheckClCd		= ""+MainFmTableModel.getValueAt(i01,ColClCd);			//荷主コード
							if(CheckLoc.equals((String)StockRt[i][T100_StockRt.ColLoc])
									&& CheckItemCd.equals( (String)StockRt[i][T100_StockRt.ColItemCd])
									&& CheckLot.equals( (String)StockRt[i][T100_StockRt.ColLot])
									&& CheckExpDate.equals((String)StockRt[i][T100_StockRt.ColExpdate])
									&& CheckActualDate.equals((String)StockRt[i][T100_StockRt.ColActualDate])
									
								) {
								
								if(0!=(int)StockRt[i][T100_StockRt.ColShipPlanQty]) {
									ShipPlanQtyErr = true;
								}
								if(CheckBefoureQty!=(int)StockRt[i][T100_StockRt.ColQty]) {
									StockQtyErr	= true;
								}
								
								UnHitFg = false;
								i01=RowCount+1;
							}
						}
						if(UnHitFg) {
							StockUnHitRow.add(i);
						}
					}
					//在庫⇒登録情報チェックしたので登録情報⇒在庫チェック
					for(int i01=0;i01<RowCount;i01++) {
						boolean UnHitFg = true;
						String CheckFg			= ""+MainFmTableModel.getValueAt(i01,ColFg);			//Fg
						String CheckLoc			= ""+MainFmTableModel.getValueAt(i01,ColLoc);			//ロケ
						String CheckLocName		= ""+MainFmTableModel.getValueAt(i01,ColLocName);		//ロケ名
						String CheckItemCd		= ""+MainFmTableModel.getValueAt(i01,ColItemCd);		//商品CD
						String CheckItemName	= ""+MainFmTableModel.getValueAt(i01,ColItemName);		//商品名
						String CheckLot			= ""+MainFmTableModel.getValueAt(i01,ColLot);			//ロット
						String CheckExpDate		= ""+MainFmTableModel.getValueAt(i01,ColExpDate);		//賞味期限
						String CheckActualDate	= ""+MainFmTableModel.getValueAt(i01,ColActualDate);	//入荷日
						int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColBefoureQty));		//調整前在庫
						int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAfterQty));		//調整後在庫
						int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAdjustQty));		//棚卸調整数
						String CheckMsg			= ""+MainFmTableModel.getValueAt(i01,ColMsg);			//調整コメント
						String CheckWhCd		= ""+MainFmTableModel.getValueAt(i01,ColWhCd);			//倉庫コード
						String CheckClCd		= ""+MainFmTableModel.getValueAt(i01,ColClCd);			//荷主コード
						for(int i=0;i<StockRt.length;i++) {
							if(CheckLoc.equals((String)StockRt[i][T100_StockRt.ColLoc])
									&& CheckItemCd.equals( (String)StockRt[i][T100_StockRt.ColItemCd])
									&& CheckLot.equals( (String)StockRt[i][T100_StockRt.ColLot])
									&& CheckExpDate.equals((String)StockRt[i][T100_StockRt.ColExpdate])
									&& CheckActualDate.equals((String)StockRt[i][T100_StockRt.ColActualDate])
								) {
								UnHitFg = false;
								i=StockRt.length+1;
							}
						}
						if(UnHitFg) {
							if(0!=CheckBefoureQty) {
								StockQtyErr	= true;
							}
						}
					}
					
					if(ShipEntryUnFixErr||ShipPlanQtyErr||StockQtyErr) {
						String Msg = "";
						if(ShipEntryUnFixErr	) {Msg	= Msg+"棚卸情報入力中に見受けられますがええのん？ 一旦止めるね。\n";}
						if(ShipPlanQtyErr		) {Msg	= Msg+"棚卸登録中に引当しました？ ということで登録は断る\n";}
						if(StockQtyErr			) {Msg	= Msg+"棚卸登録に在庫情報が動いてるんだが！！ ということで登録は断る\n";}
						JOptionPane.showMessageDialog(null, Msg);
						KickFg = false;
					}
					if(KickFg) {
						if(null!=StockUnHitRow && 0<StockUnHitRow.size() && NoMsStockZero.isSelected()) {
							int option = JOptionPane.showConfirmDialog(null, "ここに表示されていない在庫をゼロにしようとしてるのだけど\n"
																					+ "Yesを押して一回全部表示するので確認しませんか？\n"
																					+ "深呼吸して確認した方がいいと思うの","更新確認", JOptionPane.YES_NO_OPTION,
								      JOptionPane.WARNING_MESSAGE);
							KickFg = false;
							if (option == JOptionPane.YES_OPTION){
								
							}else {
								KickFg = true;
							}
							
							for(int i=0;i<StockUnHitRow.size();i++) {
								Object[] setOb = new Object[RtStockInventory().length];
								
								setOb[ColFg]			= false;			//Fg
								setOb[ColLoc] 			= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColLoc];			//ロケ
								setOb[ColLocName] 		= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColLocName];		//ロケ名
								setOb[ColItemCd] 		= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColItemCd];		//商品CD
								setOb[ColItemName] 	= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColItemName01];	//商品名
								setOb[ColLot] 			= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColLot];			//ロット
								setOb[ColExpDate] 		= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColExpdate];		//賞味期限
								setOb[ColActualDate] 	= (String)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColActualDate];	//入荷日
								setOb[ColBefoureQty] 	= (int)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColQty];				//調整前在庫
								setOb[ColAfterQty] 	= 0;					//調整後在庫
								setOb[ColMsg] 			= "";					//調整コメント
								setOb[ColWhCd] 		= GetTgtWhCd;			//倉庫コード
								setOb[ColClCd] 		= GetTgtClCd;			//荷主コード
								setOb[ColAdjustQty]	= -1*(int)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColQty];			//棚卸調整数
								setOb[ColShipPlanQty]	= (int)StockRt[StockUnHitRow.get(i)][T100_StockRt.ColShipPlanQty];	//棚引当済総数
								
								MainFmTableModel.addRow(setOb);
							}
						}
					}
					
					if(KickFg) {
						RowCount = MainFmTableModel.getRowCount();
						int EntryCount = 0;
						for(int i01=0;i01<RowCount;i01++) {
							String CheckFg			= ""+MainFmTableModel.getValueAt(i01,ColFg);			//Fg
							String CheckLoc			= ""+MainFmTableModel.getValueAt(i01,ColLoc);			//ロケ
							String CheckLocName		= ""+MainFmTableModel.getValueAt(i01,ColLocName);		//ロケ名
							String CheckItemCd		= ""+MainFmTableModel.getValueAt(i01,ColItemCd);		//商品CD
							String CheckItemName	= ""+MainFmTableModel.getValueAt(i01,ColItemName);		//商品名
							String CheckLot			= ""+MainFmTableModel.getValueAt(i01,ColLot);			//ロット
							String CheckExpDate		= ""+MainFmTableModel.getValueAt(i01,ColExpDate);		//賞味期限
							String CheckActualDate	= ""+MainFmTableModel.getValueAt(i01,ColActualDate);	//入荷日
							int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColBefoureQty));		//調整前在庫
							int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAfterQty));		//調整後在庫
							int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAdjustQty));		//棚卸調整数
							String CheckMsg			= ""+MainFmTableModel.getValueAt(i01,ColMsg);			//調整コメント
							String CheckWhCd		= ""+MainFmTableModel.getValueAt(i01,ColWhCd);			//倉庫コード
							String CheckClCd		= ""+MainFmTableModel.getValueAt(i01,ColClCd);			//荷主コード
							
							if(0!=CheckAdjustQty) {EntryCount = EntryCount+1;}
						}
						Object[][] SetData = new Object[EntryCount][Tools100_StockQtyControl.StockQtyControlDataLayout().length];
						EntryCount = 0;
						for(int i01=0;i01<RowCount;i01++) {
							String CheckFg			= ""+MainFmTableModel.getValueAt(i01,ColFg);			//Fg
							String CheckLoc			= ""+MainFmTableModel.getValueAt(i01,ColLoc);			//ロケ
							String CheckLocName		= ""+MainFmTableModel.getValueAt(i01,ColLocName);		//ロケ名
							String CheckItemCd		= ""+MainFmTableModel.getValueAt(i01,ColItemCd);		//商品CD
							String CheckItemName	= ""+MainFmTableModel.getValueAt(i01,ColItemName);		//商品名
							String CheckLot			= ""+MainFmTableModel.getValueAt(i01,ColLot);			//ロット
							String CheckExpDate		= ""+MainFmTableModel.getValueAt(i01,ColExpDate);		//賞味期限
							String CheckActualDate	= ""+MainFmTableModel.getValueAt(i01,ColActualDate);	//入荷日
							int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColBefoureQty));		//調整前在庫
							int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAfterQty));		//調整後在庫
							int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAdjustQty));		//棚卸調整数
							String CheckMsg			= ""+MainFmTableModel.getValueAt(i01,ColMsg);			//調整コメント
							String CheckWhCd		= ""+MainFmTableModel.getValueAt(i01,ColWhCd);			//倉庫コード
							String CheckClCd		= ""+MainFmTableModel.getValueAt(i01,ColClCd);			//荷主コード
							
							if(0!=CheckAdjustQty) {
								SetData[EntryCount][Tools100_StockQtyControl.ColClCd] 			= CheckClCd;
								SetData[EntryCount][Tools100_StockQtyControl.ColWhCd] 			= CheckWhCd;
								SetData[EntryCount][Tools100_StockQtyControl.ColLoc]			= CheckLoc;
								SetData[EntryCount][Tools100_StockQtyControl.ColItemCd]		= CheckItemCd;
								SetData[EntryCount][Tools100_StockQtyControl.ColLot] 			= CheckLot;
								SetData[EntryCount][Tools100_StockQtyControl.ColExpdate] 		= CheckExpDate;
								SetData[EntryCount][Tools100_StockQtyControl.ColActualDate] 	= CheckActualDate;
								SetData[EntryCount][Tools100_StockQtyControl.ColControlQty] 	= CheckAdjustQty;
								EntryCount = EntryCount+1;
							}
						}
						
						Object[][] StockQtyControl = Tools100_StockQtyControl.StockQtyControl(SetData) ;
						ArrayList<String> ErrMsg = new ArrayList<String>();
						int FixAdjustCount = 0;
						for(int i=0;i<StockQtyControl.length;i++) {
							String GetAdjustErrType				= (String)StockQtyControl[i][Tools100_StockQtyControl.RtColErrType];				//データ種別
							String GetAdjustErrVol				= (String)StockQtyControl[i][Tools100_StockQtyControl.RtColErrVol];				//エラー事由値
							int GetAdjustErrRow					= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColErrRow];					//エラー行番号
							int GetAdjustBeforeQty				= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColBeforeQty];				//調整前総数
							int GetAdjustBeforeShipPlanQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColBeforeShipPlanQty];		//調整前引当済数
							int GetAdjustBeforePossibleQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColBeforePossibleQty];		//調整前出荷可能数
							int GetAdjustAdjustQty				= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAdjustQty];				//調整数
							int GetAdjustAfterQty				= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAfterQty];				//調整後総数
							int GetAdjustAfterShipPlanQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAfterShipPlanQty];		//調整後引当済数
							int GetAdjustAfterPossibleQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAfterPossibleQty];		//調整後出荷可能数
							
							String Err = "以下の在庫を変更しようとしてなぜか失敗しました。絶妙なタイミングでなんかやらかしてます\n"
									+"ロケ:"+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColLoc]+" 商品CD："+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColItemCd]+"\n"
									+"ロット："+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColLot]+" 賞味期限："+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColExpdate]+"\n"
									+" 入荷日："+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColActualDate]+" 調整数："+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColControlQty]+"\n";
							
							switch(GetAdjustErrType) {
								case "NoLocErr"		:	//ロケーションマスタにないデータを投入した
									Err = Err + "ロケーションマスタにないデータを投入したっす\n";
									ErrMsg.add(Err);
									break;
								case "NoItemErr"	:	//商品マスタにないデータを投入した
									Err = Err + "商品マスタにないデータを投入したっす\n";
									ErrMsg.add(Err);
									break;
								case "OverQtyErr"	:	//マイナス在庫が発生するデータを投入した
									Err = Err + "マイナス在庫発生するデータを投入したっす\n";
									ErrMsg.add(Err);
									break;
								case "EntryData"	:	//登録成功
									FixAdjustCount	= FixAdjustCount+1;
									break;
								default				:
									break;
							}
						}
						int[] AdjustNoRt	= Tools100_StockAdjustNoGet.AdjustNoRt(FixAdjustCount);
						String[] EntryClCd				= new String[FixAdjustCount];	//荷主コード
						String[] EntryWhCd				= new String[FixAdjustCount];	//倉庫コード
						String[] EntryAdjustNo			= new String[FixAdjustCount];	//調整番号
						String[] EntryAdjustReasonCd	= new String[FixAdjustCount];	//調整理由コード
						String[] EntryAdjustReasonName	= new String[FixAdjustCount];	//調整理由名
						String[] EntryAdjustdate		= new String[FixAdjustCount];	//調整日
						String[] EntryLoc				= new String[FixAdjustCount];	//調整元ロケ
						String[] EntryItemCd			= new String[FixAdjustCount];	//調整元商品CD
						String[] EntryItemName			= new String[FixAdjustCount];	//調整元商品名
						String[] EntryLot				= new String[FixAdjustCount];	//調整元ロット
						String[] EntryExpDate			= new String[FixAdjustCount];	//調整元賞味期限
						String[] EntryActualDate		= new String[FixAdjustCount];	//調整元入荷日
						String[] EntryBeforeQty			= new String[FixAdjustCount];	//調整元在庫数
						String[] EntryShipPlanQty		= new String[FixAdjustCount];	//調整元引当済数
						String[] EntryPossibleQty		= new String[FixAdjustCount];	//調整元出荷可能数
						String[] EntryAdjustQty			= new String[FixAdjustCount];	//調整数
						String[] EntryAdjustCom01		= new String[FixAdjustCount];	//調整理由コメント01
						String[] EntryAdjustCom02		= new String[FixAdjustCount];	//調整理由コメント02
						String[] EntryAdjustCom03		= new String[FixAdjustCount];	//調整理由コメント03
						String[] EntryAfterQty			= new String[FixAdjustCount];	//調整後在庫数
						String[] EntryEntryDate			= new String[FixAdjustCount];	//登録日
						String[] EntryUpdateDate		= new String[FixAdjustCount];	//更新日
						String[] EntryEntryUser			= new String[FixAdjustCount];	//登録者
						String[] EntryUpdateUser		= new String[FixAdjustCount];	//更新者
						
						String tgt_table = "WW0016StockAdjust";
						String TgtDB = "WANKO";
						int non_msg_fg = 1;
						
						
						FixAdjustCount = 0;
						
						for(int i=0;i<StockQtyControl.length;i++) {
							String GetAdjustErrType				= (String)StockQtyControl[i][Tools100_StockQtyControl.RtColErrType];				//データ種別
							String GetAdjustErrVol				= (String)StockQtyControl[i][Tools100_StockQtyControl.RtColErrVol];				//エラー事由値
							int GetAdjustErrRow					= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColErrRow];					//エラー行番号
							int GetAdjustBeforeQty				= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColBeforeQty];				//調整前総数
							int GetAdjustBeforeShipPlanQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColBeforeShipPlanQty];		//調整前引当済数
							int GetAdjustBeforePossibleQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColBeforePossibleQty];		//調整前出荷可能数
							int GetAdjustAdjustQty				= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAdjustQty];				//調整数
							int GetAdjustAfterQty				= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAfterQty];				//調整後総数
							int GetAdjustAfterShipPlanQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAfterShipPlanQty];		//調整後引当済数
							int GetAdjustAfterPossibleQty		= (int)StockQtyControl[i][Tools100_StockQtyControl.RtColAfterPossibleQty];		//調整後出荷可能数
							
							
							switch(GetAdjustErrType) {
								case "NoLocErr"		:	//ロケーションマスタにないデータを投入した
									break;
								case "NoItemErr"	:	//商品マスタにないデータを投入した
									break;
								case "OverQtyErr"	:	//マイナス在庫が発生するデータを投入した
									break;
								case "EntryData"	:	//登録成功
									EntryClCd[FixAdjustCount]				=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColClCd];	//荷主コード
									EntryWhCd[FixAdjustCount]				=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColWhCd];	//倉庫コード
									EntryAdjustNo[FixAdjustCount]			=  ""+AdjustNoRt[FixAdjustCount];	//調整番号
									EntryAdjustReasonCd[FixAdjustCount]		=  "StockInventory01";				//調整理由コード
									EntryAdjustReasonName[FixAdjustCount]	=  "棚卸在庫調整";					//調整理由名
									EntryAdjustdate[FixAdjustCount]			=  now_dtm;							//調整日
									EntryLoc[FixAdjustCount]				=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColLoc];	//調整元ロケ
									EntryItemCd[FixAdjustCount]				=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColItemCd];	//調整元商品CD
									EntryItemName[FixAdjustCount]			=  "";	//調整元商品名
									EntryLot[FixAdjustCount]				=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColLot];	//調整元ロット
									EntryExpDate[FixAdjustCount]			=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColExpdate];	//調整元賞味期限
									EntryActualDate[FixAdjustCount]			=  ""+SetData[GetAdjustErrRow][Tools100_StockQtyControl.ColActualDate];	//調整元入荷日
									EntryBeforeQty[FixAdjustCount]			=  ""+ GetAdjustBeforeQty;	//調整元在庫数
									EntryShipPlanQty[FixAdjustCount]		=  ""+GetAdjustBeforeShipPlanQty;	//調整元引当済数
									EntryPossibleQty[FixAdjustCount]		=  ""+GetAdjustBeforePossibleQty;	//調整元出荷可能数
									EntryAdjustQty[FixAdjustCount]			=  ""+ GetAdjustAdjustQty;	//調整数
									EntryAdjustCom01[FixAdjustCount]		=  "";	//調整理由コメント01
									EntryAdjustCom02[FixAdjustCount]		=  "";	//調整理由コメント02
									EntryAdjustCom03[FixAdjustCount]		=  "";	//調整理由コメント03
									EntryAfterQty[FixAdjustCount]			=  ""+GetAdjustAfterQty;	//調整後在庫数
									EntryEntryDate[FixAdjustCount]			=  now_dtm;	//登録日
									EntryUpdateDate[FixAdjustCount]			=  now_dtm;	//更新日
									EntryEntryUser[FixAdjustCount]			=  "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者
									EntryUpdateUser[FixAdjustCount]			=  "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者
									for(int i01=0;i01<RowCount;i01++) {
										String CheckFg			= ""+MainFmTableModel.getValueAt(i01,ColFg);			//Fg
										String CheckLoc			= ""+MainFmTableModel.getValueAt(i01,ColLoc);			//ロケ
										String CheckLocName		= ""+MainFmTableModel.getValueAt(i01,ColLocName);		//ロケ名
										String CheckItemCd		= ""+MainFmTableModel.getValueAt(i01,ColItemCd);		//商品CD
										String CheckItemName	= ""+MainFmTableModel.getValueAt(i01,ColItemName);		//商品名
										String CheckLot			= ""+MainFmTableModel.getValueAt(i01,ColLot);			//ロット
										String CheckExpDate		= ""+MainFmTableModel.getValueAt(i01,ColExpDate);		//賞味期限
										String CheckActualDate	= ""+MainFmTableModel.getValueAt(i01,ColActualDate);	//入荷日
										int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColBefoureQty));		//調整前在庫
										int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAfterQty));		//調整後在庫
										int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i01,ColAdjustQty));		//棚卸調整数
										String CheckMsg			= ""+MainFmTableModel.getValueAt(i01,ColMsg);			//調整コメント
										String CheckWhCd		= ""+MainFmTableModel.getValueAt(i01,ColWhCd);			//倉庫コード
										String CheckClCd		= ""+MainFmTableModel.getValueAt(i01,ColClCd);			//荷主コード
										
										if(CheckLoc.equals(EntryLoc[FixAdjustCount])
												&&CheckItemCd.equals(EntryItemCd[FixAdjustCount])
												&&CheckLot.equals(EntryLot[FixAdjustCount])
												&&CheckExpDate.equals(EntryExpDate[FixAdjustCount])
												&&CheckActualDate.equals(EntryActualDate[FixAdjustCount])
												){
											EntryItemName[FixAdjustCount]			=  CheckItemName;	//調整元商品名
											EntryAdjustCom01[FixAdjustCount]		=  CheckMsg;		//調整理由コメント01
										}
									}
									FixAdjustCount	= FixAdjustCount+1;
									break;
								default				:
									break;
							}
						}
						Object[][] AdjustSetData = {
								 {"ClCd"				,"1"	,"0"	,"Key"	,EntryClCd				}	//荷主コード
								,{"WhCd"				,"1"	,"0"	,"Key"	,EntryWhCd				}	//倉庫コード
								,{"AdjustNo"			,"1"	,"0"	,"Key"	,EntryAdjustNo			}	//調整番号
								,{"AdjustReasonCd"		,"1"	,"0"	,""		,EntryAdjustReasonCd	}	//調整理由コード
								,{"AdjustReasonName"	,"1"	,"0"	,""		,EntryAdjustReasonName	}	//調整理由名
								,{"Adjustdate"			,"1"	,"0"	,""		,EntryAdjustdate		}	//調整日
								,{"Loc"					,"1"	,"0"	,""		,EntryLoc				}	//調整元ロケ
								,{"ItemCd"				,"1"	,"0"	,""		,EntryItemCd			}	//調整元商品CD
								,{"ItemName"			,"1"	,"0"	,""		,EntryItemName			}	//調整元商品名
								,{"Lot"					,"1"	,"0"	,""		,EntryLot				}	//調整元ロット
								,{"ExpDate"				,"1"	,"0"	,""		,EntryExpDate			}	//調整元賞味期限
								,{"ActualDate"			,"1"	,"0"	,""		,EntryActualDate		}	//調整元入荷日
								,{"BeforeQty"			,"1"	,"0"	,""		,EntryBeforeQty			}	//調整元在庫数
								,{"ShipPlanQty"			,"1"	,"0"	,""		,EntryShipPlanQty		}	//調整元引当済数
								,{"PossibleQty"			,"1"	,"0"	,""		,EntryPossibleQty		}	//調整元出荷可能数
								,{"AdjustQty"			,"1"	,"0"	,""		,EntryAdjustQty			}	//調整数
								,{"AdjustCom01"			,"1"	,"0"	,""		,EntryAdjustCom01		}	//調整理由コメント01
								,{"AdjustCom02"			,"1"	,"0"	,""		,EntryAdjustCom02		}	//調整理由コメント02
								,{"AdjustCom03"			,"1"	,"0"	,""		,EntryAdjustCom03		}	//調整理由コメント03
								,{"AfterQty"			,"1"	,"0"	,""		,EntryAfterQty			}	//調整後在庫数
								,{"EntryDate"			,"1"	,"0"	,""		,EntryEntryDate			}	//登録日
								,{"UpdateDate"			,"1"	,"0"	,""		,EntryUpdateDate		}	//更新日
								,{"EntryUser"			,"1"	,"0"	,""		,EntryEntryUser			}	//登録者
								,{"UpdateUser"			,"1"	,"0"	,""		,EntryUpdateUser		}	//更新者
								};
						A100_InsertUpdateSQL.InsertUpdateSomeRecord(AdjustSetData, tgt_table, TgtDB, non_msg_fg);
						
						if(null!=ErrMsg && 0<ErrMsg.size()) {
							ErrView(ErrMsg);
						}
						JOptionPane.showMessageDialog(null, "後でなんかあったとき困るので、登録した棚卸情報の保管先を指定してしやがれ");
						B100_TableControl.TableOutPutExcel("出力先選択","棚卸登録情報(対象ロケ"+InventoryTgtLoc+")",tb01);
						JOptionPane.showMessageDialog(null, "処理終了");
					}
					
					RenewFg = true;
				}
			}
		});
		
		//棚卸データ取得ボタン押下時の挙動
		InventoryDataGetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					SetX=main_fm.getX();
					SetY=main_fm.getY();
					
					main_fm.setVisible(false);
					main_fm.dispose();
					
					String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
					WT100_Stock_31_InventryDataArrayEntry.StockInventryDataArrayEntry(0, 0, GetTgtLoc,null);
					RenewFg = true;
				}
			}
		});
		
		//明細反映ボタン押下時の挙動
		MsEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetLoc			= B100_TextControl.Trim(TB_Loc.getText());
					String GetLocName		= B100_TextControl.Trim(TB_LocName.getText());
					String GetItemCd		= B100_TextControl.Trim(TB_ItemCd.getText());
					String GetItemName		= B100_TextControl.Trim(TB_ItemName.getText());
					String GetLot			= B100_TextControl.Trim(TB_Lot.getText());
					String GetExpDate		= B100_TextControl.TextToDate(TB_ExpDate.getText());
					String GetActualDate	= B100_TextControl.TextToDate(TB_ActualDate.getText());
					
					int GetBefoureQty		= B100_TextControl.TextToInt(TB_BefoureQty.getText());
					int GetAfterQty			= B100_TextControl.TextToInt(TB_AfterQty.getText());
					int GetAdjustQty		= 0;
					String GetMsg			= B100_TextControl.Trim(TB_Msg.getText());
					
					String GetTgtWhCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_TgtWhCd.getSelectedIndex()]);
					String GetTgtClCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchClList[1][TB_TgtClCd.getSelectedIndex()]);
					String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
					
					boolean UnHitFg = true;
					
					GetAdjustQty			= GetAdjustQty - GetBefoureQty;
					
					int RowCount = MainFmTableModel.getRowCount();
					int ColCount = MainFmTableModel.getColumnCount();
					
					for(int i=0;i<RowCount;i++) {
						String CheckFg			= ""+MainFmTableModel.getValueAt(i,ColFg);				//Fg
						String CheckLoc			= ""+MainFmTableModel.getValueAt(i,ColLoc);			//ロケ
						String CheckLocName		= ""+MainFmTableModel.getValueAt(i,ColLocName);		//ロケ名
						String CheckItemCd		= ""+MainFmTableModel.getValueAt(i,ColItemCd);			//商品CD
						String CheckItemName	= ""+MainFmTableModel.getValueAt(i,ColItemName);		//商品名
						String CheckLot			= ""+MainFmTableModel.getValueAt(i,ColLot);			//ロット
						String CheckExpDate		= ""+MainFmTableModel.getValueAt(i,ColExpDate);		//賞味期限
						String CheckActualDate	= ""+MainFmTableModel.getValueAt(i,ColActualDate);	//入荷日
						int CheckBefoureQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColBefoureQty));	//調整前在庫
						int CheckAfterQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColAfterQty));		//調整後在庫
						int CheckAdjustQty	= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColAdjustQty));	//棚卸調整数
						String CheckMsg			= ""+MainFmTableModel.getValueAt(i,ColMsg);			//調整コメント
						String CheckWhCd		= ""+MainFmTableModel.getValueAt(i,ColWhCd);			//倉庫コード
						String CheckClCd		= ""+MainFmTableModel.getValueAt(i,ColClCd);			//荷主コード
						
						if(CheckLoc.equals(GetLoc)
								&& CheckItemCd.equals(GetItemCd)
								&& CheckLot.equals(GetLot)
								&& CheckExpDate.equals(GetExpDate)
								&& CheckActualDate.equals(GetActualDate)
								) {
							GetBefoureQty	= CheckBefoureQty;
							GetAdjustQty	= GetAfterQty - GetBefoureQty;
							
							TB_BefoureQty.setText(""+GetBefoureQty);
							TB_AdjustQty.setText(""+GetAdjustQty);
							
							MainFmTableModel.setValueAt(GetBefoureQty,i,ColBefoureQty);	//調整前在庫
							MainFmTableModel.setValueAt(GetAfterQty,i,ColAfterQty);		//調整後在庫
							MainFmTableModel.setValueAt(GetAdjustQty,i,ColAdjustQty);		//棚卸調整数
							MainFmTableModel.setValueAt(GetMsg,i,ColMsg);					//調整コメント
							
							MainFmTableModel.setValueAt(true,i,ColFg);				//Fg
							
							UnHitFg = false;
						}else {
							MainFmTableModel.setValueAt(false,i,ColFg);				//Fg
						}
					}
					if(UnHitFg) {
						Object[][] CheckData = new Object[1][DefinitionRt().length];
						CheckData[0][ColInventoryDataWhCd]			= GetTgtWhCd;		//倉庫コード
						CheckData[0][ColInventoryDataClCd]			= GetTgtClCd;		//荷主コード
						CheckData[0][ColInventoryDataLoc]			= GetLoc;			//ロケ
						CheckData[0][ColInventoryDataItemCD]			= GetItemCd;		//商品CD
						CheckData[0][ColInventoryDataLot]			= GetLot;			//ロット
						CheckData[0][ColInventoryDataExpDate]		= GetExpDate;		//賞味期限
						CheckData[0][ColInventoryDataActualDate]	= GetActualDate;	//入荷日
						CheckData[0][ColInventoryDataAfterQty]		= GetAfterQty;		//調整後在庫
						CheckData[0][ColInventoryDataMsg]			= GetMsg;			//調整コメント
						
						Object[][] GetDataCheck	= GetDataCheck(GetTgtWhCd,GetTgtClCd,CheckData,GetTgtLoc);
						if(0<GetDataCheck.length) {
							for(int i=0;i<GetDataCheck.length;i++) {
								if(GetDataCheck[i][ColLoc].equals(GetLoc)							//ロケ
										&& GetDataCheck[i][ColItemCd].equals(GetItemCd)			//商品CD
										&& GetDataCheck[i][ColLot].equals(GetLot)					//ロット
										&& GetDataCheck[i][ColExpDate].equals(GetExpDate)			//賞味期限
										&& GetDataCheck[i][ColActualDate].equals(GetActualDate)	//入荷日
										) {
									GetDataCheck[i][ColFg]	= true;
									MainFmTableModel.addRow(GetDataCheck[i]);
									
									if(0!=(int)GetDataCheck[i][ColShipPlanQty]) {
										JOptionPane.showMessageDialog(null, "引当中在庫があるので棚卸による在庫更新はお断りします");
										main_fm.setVisible(false);
										main_fm.remove(InventoryKickBtn);
										main_fm.setVisible(true);
									}
									
									i=GetDataCheck.length+1;
								}
							}
						}
					}
					int TgtRow = -1;
					RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							TgtRow	= i;
						}
					}
					RenewFg = true;
					
					if(0<=TgtRow) {
						MainFmTableModel.setValueAt(true, TgtRow, 0);
					}
					
				}
			}
		});
		
		//対象在庫検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					MsEntryDefaultSet(MsEntrySet);
					
					int RowCount = MainFmTableModel.getRowCount();
					int ColCount = MainFmTableModel.getColumnCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					
					String GetTgtWhCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_TgtWhCd.getSelectedIndex()]);
					String GetTgtClCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchClList[1][TB_TgtClCd.getSelectedIndex()]);
					String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
					
					Object[][] StockRt	= StockRt(GetTgtWhCd,GetTgtClCd,GetTgtLoc);
					InventoryTgtLoc		= GetTgtLoc;
					
					boolean CheckFg = true;
					for(int i=0;i<StockRt.length;i++) {
						String GetClCd			= (String)StockRt[i][T100_StockRt.ColClCd];			//荷主コード
						String GetCLName		= (String)StockRt[i][T100_StockRt.ColCLName];			//荷主表記名
						String GetWhCd			= (String)StockRt[i][T100_StockRt.ColWhCd];			//倉庫コード
						String GetClWHName		= (String)StockRt[i][T100_StockRt.ColClWHName];		//担当倉庫名
						String GetClGpCD		= (String)StockRt[i][T100_StockRt.ColClGpCD];			//荷主グループCD
						String GetClGpName		= (String)StockRt[i][T100_StockRt.ColClGpName];		//グループ名1
						String GetLoc			= (String)StockRt[i][T100_StockRt.ColLoc];				//ロケーション
						String GetLocName		= (String)StockRt[i][T100_StockRt.ColLocName];			//ロケーション名
						int GetType				= (int)StockRt[i][T100_StockRt.ColType];				//ロケタイプ
						String GetItemCd		= (String)StockRt[i][T100_StockRt.ColItemCd];			//商品コード
						String GetLot			= (String)StockRt[i][T100_StockRt.ColLot];				//ロット
						String GetExpdate		= (String)StockRt[i][T100_StockRt.ColExpdate];			//消費期限
						String GetActualDate	= (String)StockRt[i][T100_StockRt.ColActualDate];		//入荷実績日
						int GetQty				= (int)StockRt[i][T100_StockRt.ColQty];				//総数量
						int GetShipPlanQty		= (int)StockRt[i][T100_StockRt.ColShipPlanQty];		//引当済総数
						int GetPossibleQty		= (int)StockRt[i][T100_StockRt.ColPossibleQty];		//出荷可能総数
						String GetItemName		= (String)StockRt[i][T100_StockRt.ColItemName];		//商品名
						String GetItemName01	= (String)StockRt[i][T100_StockRt.ColItemName01];		//商品表記名
						String GetItemName02	= (String)StockRt[i][T100_StockRt.ColItemName02];		//商品正式名
						String GetItemName03	= (String)StockRt[i][T100_StockRt.ColItemName03];		//商品略名
						String GetClItemCd		= (String)StockRt[i][T100_StockRt.ColClItemCd];		//荷主商品コード
						String GetJanCd			= (String)StockRt[i][T100_StockRt.ColJanCd];			//ソースマーク_BCD（バラ）
						String GetItemMdNo		= (String)StockRt[i][T100_StockRt.ColItemMdNo];		//商品型番
						int GetCtUnitQty		= (int)StockRt[i][T100_StockRt.ColCtUnitQty];			//カートン入数
						int GetCsUnitQty		= (int)StockRt[i][T100_StockRt.ColCsUnitQty];			//ケース入数
						int GetPlUnitQty		= (int)StockRt[i][T100_StockRt.ColPlUnitQty];			//パレット入数
						String GetUnitName		= (String)StockRt[i][T100_StockRt.ColUnitName];		//商品単位
						String GetCtUnitName	= (String)StockRt[i][T100_StockRt.ColCtUnitName];		//カートン商品単位
						String GetCsUnitName	= (String)StockRt[i][T100_StockRt.ColCsUnitName];		//ケース商品単位
						String GetPlUnitName	= (String)StockRt[i][T100_StockRt.ColPlUnitName];		//パレット商品単位
						String GetEntryDate		= (String)StockRt[i][T100_StockRt.ColEntryDate];		//登録日時
						String GetUpdateDate	= (String)StockRt[i][T100_StockRt.ColUpdateDate];		//更新日時
						String GetEntryUser		= (String)StockRt[i][T100_StockRt.ColEntryUser];		//登録者
						String GetUpdateUser	= (String)StockRt[i][T100_StockRt.ColUpdateUser];		//更新者
						int GetBrQty			= (int)StockRt[i][T100_StockRt.ColBrQty];				//バラ数量
						int GetBrShipPlanQty	= (int)StockRt[i][T100_StockRt.ColBrShipPlanQty];		//引当済バラ数
						int GetBrPossibleQty	= (int)StockRt[i][T100_StockRt.ColBrPossibleQty];		//出荷可能バラ数
						int GetCtQty			= (int)StockRt[i][T100_StockRt.ColCtQty];				//カートン数量
						int GetCtShipPlanQty	= (int)StockRt[i][T100_StockRt.ColCtShipPlanQty];		//引当済カートン数
						int GetCtPossibleQty	= (int)StockRt[i][T100_StockRt.ColCtPossibleQty];		//出荷可能カートン数
						int GetCsQty			= (int)StockRt[i][T100_StockRt.ColCsQty];				//ケース数量
						int GetCsShipPlanQty	= (int)StockRt[i][T100_StockRt.ColCsShipPlanQty];		//引当済ケース数
						int GetCsPossibleQty	= (int)StockRt[i][T100_StockRt.ColCsPossibleQty];		//出荷可能ケース数
						int GetPlQty			= (int)StockRt[i][T100_StockRt.ColPlQty];				//パレット数量
						int GetPlShipPlanQty	= (int)StockRt[i][T100_StockRt.ColPlShipPlanQty];		//引当済パレット数
						int GetPlPossibleQty	= (int)StockRt[i][T100_StockRt.ColPlPossibleQty];		//出荷可能パレット数
						
						Object[] setOb = new Object[ColCount];
						setOb[ColFg]			= false;			//Fg
						setOb[ColLoc] 			= GetLoc;			//ロケ
						setOb[ColLocName] 		= GetLocName;		//ロケ名
						setOb[ColItemCd] 		= GetItemCd;		//商品CD
						setOb[ColItemName] 	= GetItemName01;	//商品名
						setOb[ColLot] 			= GetLot;			//ロット
						setOb[ColExpDate] 		= GetExpdate;		//賞味期限
						setOb[ColActualDate] 	= GetActualDate;	//入荷日
						setOb[ColBefoureQty] 	= GetQty;			//調整前在庫
						setOb[ColAfterQty] 	= GetQty;			//調整後在庫
						setOb[ColMsg] 			= "";				//調整コメント
						setOb[ColWhCd] 		= GetWhCd;			//倉庫コード
						setOb[ColClCd] 		= GetClCd;			//荷主コード
						setOb[ColAdjustQty]	= 0;				//棚卸調整数
						setOb[ColShipPlanQty]	= GetShipPlanQty;	//棚引当済総数
						
						MainFmTableModel.addRow(setOb);
						
						if(0!=GetShipPlanQty) {
							CheckFg = false;
						}
					}
					if(0<StockRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					
					if(CheckFg) {
						InventoryStandby		= true;
						AfterStockZeroSet	 	= true;
						main_fm.setVisible(false);
						main_fm.add(InventoryKickBtn);
						main_fm.setVisible(true);
					}else {
						InventoryStandby		= false;
						AfterStockZeroSet	 	= true;
						JOptionPane.showMessageDialog(null, "引当中在庫があるので棚卸による在庫更新はお断りします");
						main_fm.setVisible(false);
						main_fm.remove(InventoryKickBtn);
						main_fm.setVisible(true);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//棚卸後在庫更新ボタン押下時の挙動
		AfterStockSetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						if(AfterStockZeroSet) {
							int NowStock 	= Integer.parseInt(""+MainFmTableModel.getValueAt(i, ColBefoureQty));
							int AfterStock	= 0;
							MainFmTableModel.setValueAt(AfterStock, i, ColAfterQty);
							MainFmTableModel.setValueAt(AfterStock-NowStock, i, ColAdjustQty);
						}else {
							int NowStock 	= Integer.parseInt(""+MainFmTableModel.getValueAt(i, ColBefoureQty));
							int AfterStock	= NowStock;
							MainFmTableModel.setValueAt(AfterStock, i, ColAfterQty);
							MainFmTableModel.setValueAt(AfterStock-NowStock, i, ColAdjustQty);
						}
					}
					if(AfterStockZeroSet) {
						AfterStockZeroSet=false;
					}else {
						AfterStockZeroSet=true;
					}
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		MainFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					MsEntryDefaultSet(MsEntrySet);
					
					if(B100_DefaultVariable.ActualDateUnControl) {
						TB_ActualDate.setText(B100_DefaultVariable.DefaultActualDate);
						TB_ActualDate.setEnabled(false);
					}
					
					int row_count = tb01.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							MainFmTableModel.setValueAt(setBL, i, 0);
						}else {
							if((boolean)MainFmTableModel.getValueAt(i, 0)) {
								String GetFg			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColFg));						//Fg
								String GetLoc			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColLoc));						//ロケ
								String GetLocName		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColLocName));				//ロケ名
								String GetItemCd		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColItemCd));					//商品CD
								String GetItemName		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColItemName));				//商品名
								String GetLot			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColLot));						//ロット
								String GetExpDate		= B100_TextControl.TextToDate(""+MainFmTableModel.getValueAt(i,ColExpDate));			//賞味期限
								String GetActualDate	= B100_TextControl.TextToDate(""+MainFmTableModel.getValueAt(i,ColActualDate));		//入荷日
								int GetBefoureQty		= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColBefoureQty));		//調整前在庫
								int GetAfterQty			= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColAfterQty));			//調整後在庫
								int GetAdjustQty		= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColAdjustQty));		//棚卸調整数
								String GetMsg			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColMsg));						//調整コメント
								String GetWhCd			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColWhCd));					//倉庫コード
								String GetClCd			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i,ColClCd));					//荷主コード
								
								MsEntryDataSet(MsEntrySet,
										GetLoc,
										GetLocName,
										GetItemCd,
										GetItemName,
										GetLot,
										GetExpDate,
										GetActualDate,
										GetBefoureQty,
										GetAfterQty,
										GetAdjustQty,
										GetMsg,
										GetWhCd,
										GetClCd);
							}
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutCsv("出力先選択","棚卸情報検索結果_対象ロケ("+InventoryTgtLoc+")で始まる",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","棚卸情報検索結果_対象ロケ("+InventoryTgtLoc+")で始まる",tb01);
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});
	}
	
	public static Object[][] GetDataCheck(String TgtWhCd,String TgtClCd,Object[][] InventoryData,String TgtLoc){
		//引き渡された棚卸結果データのエラーチェック
		ArrayList<String> ErrMsg	= new ArrayList<String>();
		
		ArrayList<String>	SearchTgtItemCd = new ArrayList<String>();
		
		//在庫情報取得
		Object[][] StockRt	= StockRt(TgtWhCd,TgtClCd,TgtLoc);
		
		//棚卸情報―在庫情報一致行格納用
		int[][] HitRow	= new int[InventoryData.length][2];
		
		ArrayList<String>	AddInventoryDataWhCd		= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataClCd		= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataLoc			= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataLocName		= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataItemCD		= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataItemName	= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataLot			= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataExpDate		= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataActualDate	= new ArrayList<String>();
		ArrayList<String>	AddInventoryDataMsg			= new ArrayList<String>();
		
		//倉庫・荷主整合性エラー
		for(int i=0;i<InventoryData.length;i++) {
			HitRow[i][0] = -1;
			HitRow[i][1] = -1;
			
			InventoryData[i][ColInventoryDataWhCd]			= B100_TextControl.Trim((String)InventoryData[i][ColInventoryDataWhCd]);
			InventoryData[i][ColInventoryDataClCd]			= B100_TextControl.Trim((String)InventoryData[i][ColInventoryDataClCd]);
			InventoryData[i][ColInventoryDataLoc]			= B100_TextControl.Trim((String)InventoryData[i][ColInventoryDataLoc]);
			InventoryData[i][ColInventoryDataItemCD]			= B100_TextControl.Trim((String)InventoryData[i][ColInventoryDataItemCD]);
			InventoryData[i][ColInventoryDataLot]			= B100_TextControl.Trim((String)InventoryData[i][ColInventoryDataLot]);
			InventoryData[i][ColInventoryDataExpDate]		= B100_TextControl.TextToDate((String)InventoryData[i][ColInventoryDataExpDate]);
			InventoryData[i][ColInventoryDataActualDate]	= B100_TextControl.TextToDate((String)InventoryData[i][ColInventoryDataActualDate]);
			InventoryData[i][ColInventoryDataAfterQty]		= B100_TextControl.TextToInt(""+InventoryData[i][ColInventoryDataAfterQty]);
			InventoryData[i][ColInventoryDataMsg]			= B100_TextControl.Trim((String)InventoryData[i][ColInventoryDataMsg]);
			
			if(B100_DefaultVariable.ActualDateUnControl) {
				InventoryData[i][ColInventoryDataActualDate]	= B100_DefaultVariable.DefaultActualDate;
			}else {
				if("".equals((String)InventoryData[i][ColInventoryDataActualDate])) {
					InventoryData[i][ColInventoryDataActualDate]	= B100_DefaultVariable.DefaultActualDate;
				}else {
					
				}
			}
			
			if("".equals((String)InventoryData[i][ColInventoryDataExpDate])) {
				InventoryData[i][ColInventoryDataExpDate] = B100_DefaultVariable.DefaultExpDate;
			}
			
			SearchTgtItemCd.add((String)InventoryData[i][ColInventoryDataItemCD]);
			boolean UnErrFg	= true;
			if(!TgtWhCd.equals((String)InventoryData[i][ColInventoryDataWhCd])) {
				int Row = i+1;
				ErrMsg.add("棚卸データエラー:"+Row+"行目("+(String)InventoryData[i][ColInventoryDataWhCd]+")は対象倉庫ではないです");
				UnErrFg	= false;
			}
			if(!TgtClCd.equals((String)InventoryData[i][ColInventoryDataClCd])) {
				int Row = i+1;
				ErrMsg.add("棚卸データエラー:"+Row+"行目("+(String)InventoryData[i][ColInventoryDataClCd]+")は対象荷主ではないです");
				UnErrFg	= false;
			}
			
			if(UnErrFg) {
				boolean UnHitFg	= true;
				for(int i01=0;i01<StockRt.length;i01++) {
					if(
						((String)InventoryData[i][ColInventoryDataWhCd]).equals((String)StockRt[i01][T100_StockRt.ColWhCd])
						&& ((String)InventoryData[i][ColInventoryDataClCd]).equals((String)StockRt[i01][T100_StockRt.ColClCd])
						&& ((String)InventoryData[i][ColInventoryDataLoc]).equals((String)StockRt[i01][T100_StockRt.ColLoc])
						&& ((String)InventoryData[i][ColInventoryDataItemCD]).equals((String)StockRt[i01][T100_StockRt.ColItemCd])
						&& ((String)InventoryData[i][ColInventoryDataLot]).equals((String)StockRt[i01][T100_StockRt.ColLot])
						&& ((String)InventoryData[i][ColInventoryDataExpDate]).equals((String)StockRt[i01][T100_StockRt.ColExpdate])
						&& ((String)InventoryData[i][ColInventoryDataActualDate]).equals((String)StockRt[i01][T100_StockRt.ColActualDate])
						) {
						HitRow[i][0]	= i01;
						UnHitFg	= false;
						i01=StockRt.length+1;
					}
				}
				if(UnHitFg) {
					for(int i01=0;i01<AddInventoryDataWhCd.size();i01++) {
						if(
							AddInventoryDataWhCd.get(i01).equals((String)InventoryData[i][ColInventoryDataWhCd])
							&& AddInventoryDataClCd.get(i01).equals((String)InventoryData[i][ColInventoryDataClCd])
							&& AddInventoryDataLoc.get(i01).equals((String)InventoryData[i][ColInventoryDataLoc])
							&& AddInventoryDataItemCD.get(i01).equals((String)InventoryData[i][ColInventoryDataItemCD])
							&& AddInventoryDataLot.get(i01).equals((String)InventoryData[i][ColInventoryDataLot])
							&& AddInventoryDataExpDate.get(i01).equals((String)InventoryData[i][ColInventoryDataExpDate])
							&& AddInventoryDataActualDate.get(i01).equals((String)InventoryData[i][ColInventoryDataActualDate])
							) {
							HitRow[i][1]	= i01;
							UnHitFg	= false;
							i01=AddInventoryDataWhCd.size()+1;
						}
					}
					
					if(UnHitFg) {
						HitRow[i][1]	= AddInventoryDataWhCd.size();
						AddInventoryDataWhCd.add((String)InventoryData[i][ColInventoryDataWhCd]);
						AddInventoryDataClCd.add((String)InventoryData[i][ColInventoryDataClCd]);
						AddInventoryDataLoc.add((String)InventoryData[i][ColInventoryDataLoc]);
						AddInventoryDataLocName.add("");
						AddInventoryDataItemCD.add((String)InventoryData[i][ColInventoryDataItemCD]);
						AddInventoryDataItemName.add("");
						AddInventoryDataLot.add((String)InventoryData[i][ColInventoryDataLot]);
						AddInventoryDataExpDate.add((String)InventoryData[i][ColInventoryDataExpDate]);
						AddInventoryDataActualDate.add((String)InventoryData[i][ColInventoryDataActualDate]);
						AddInventoryDataMsg.add((String)InventoryData[i][ColInventoryDataMsg]);
					}
				}
			}
		}
		//マスタ整合性エラー
		Object[][] LocationMstRt	= LocationMstRt(TgtWhCd,TgtClCd,TgtLoc);
		Object[][] ItemMstRt 		= ItemMstRt(TgtClCd,SearchTgtItemCd);
		for(int i=0;i<AddInventoryDataWhCd.size();i++) {
			boolean UnHitFg	= true;
			for(int i01=0;i01<LocationMstRt.length;i01++) {
				if(AddInventoryDataLoc.get(i).equals((String)LocationMstRt[i01][M100_LocationMstRt.ColLoc])) {
					AddInventoryDataLocName.set(i, (String)LocationMstRt[i01][M100_LocationMstRt.ColLocName]);
					UnHitFg	= false;
					i01=LocationMstRt.length+1;
				}
			}
			
			if(UnHitFg) {
				ErrMsg.add("棚卸データエラー:("+AddInventoryDataLoc.get(i)+")は棚卸範囲のロケーションマスタに存在しないロケです");
			}
			
			UnHitFg	= true;
			for(int i01=0;i01<ItemMstRt.length;i01++) {
				if(AddInventoryDataItemCD.get(i).equals((String)ItemMstRt[i01][M100_ItemMstRt.ColItemCd])) {
					AddInventoryDataItemName.set(i, (String)ItemMstRt[i01][M100_ItemMstRt.ColItemName01]);
					UnHitFg	= false;
					i01=ItemMstRt.length+1;
				}
			}
			if(UnHitFg) {
				ErrMsg.add("棚卸データエラー:("+AddInventoryDataItemCD.get(i)+")は商品マスタに存在しないです");
			}
		}
		Object[][] Rt = new Object[0][RtStockInventory().length];
		if(null!=ErrMsg && 0==ErrMsg.size()) {
			Rt = new Object[StockRt.length+AddInventoryDataWhCd.size()][RtStockInventory().length];
			int RowCount = 0;
			for(int i=0;i<StockRt.length;i++) {
				Rt[RowCount][ColFg]				= false;											//Fg
				Rt[RowCount][ColLoc] 			= (String)StockRt[i][T100_StockRt.ColLoc];			//ロケ
				Rt[RowCount][ColLocName] 		= (String)StockRt[i][T100_StockRt.ColLocName];		//ロケ名
				Rt[RowCount][ColItemCd] 		= (String)StockRt[i][T100_StockRt.ColItemCd];		//商品CD
				Rt[RowCount][ColItemName] 		= (String)StockRt[i][T100_StockRt.ColItemName01];	//商品名
				Rt[RowCount][ColLot] 			= (String)StockRt[i][T100_StockRt.ColLot];			//ロット
				Rt[RowCount][ColExpDate] 		= (String)StockRt[i][T100_StockRt.ColExpdate];		//賞味期限
				Rt[RowCount][ColActualDate] 	= (String)StockRt[i][T100_StockRt.ColActualDate];	//入荷日
				Rt[RowCount][ColBefoureQty] 	= (int)StockRt[i][T100_StockRt.ColQty];			//調整前在庫
				Rt[RowCount][ColAfterQty] 		= 0;												//調整後在庫
				Rt[RowCount][ColMsg] 			= "";												//調整コメント
				Rt[RowCount][ColWhCd] 			= (String)StockRt[i][T100_StockRt.ColWhCd];		//倉庫コード
				Rt[RowCount][ColClCd] 			= (String)StockRt[i][T100_StockRt.ColClCd];		//荷主コード
				Rt[RowCount][ColAdjustQty]	= 0;												//棚卸調整数
				Rt[RowCount][ColShipPlanQty]	= (int)StockRt[i][T100_StockRt.ColShipPlanQty];	//引当済総数
				RowCount = RowCount+1;
			}
			for(int i=0;i<HitRow.length;i++) {
				if(-1!=HitRow[i][1]) {
					HitRow[i][1]	= HitRow[i][1]+RowCount;
				}
			}
			for(int i=0;i<AddInventoryDataWhCd.size();i++) {
				Rt[RowCount][ColFg]				= false;											//Fg
				Rt[RowCount][ColLoc] 			= AddInventoryDataLoc.get(i);						//ロケ
				Rt[RowCount][ColLocName] 		= AddInventoryDataLocName.get(i);					//ロケ名
				Rt[RowCount][ColItemCd] 		= AddInventoryDataItemCD.get(i);					//商品CD
				Rt[RowCount][ColItemName] 		= AddInventoryDataItemName.get(i);					//商品名
				Rt[RowCount][ColLot] 			= AddInventoryDataLot.get(i);						//ロット
				Rt[RowCount][ColExpDate] 		= AddInventoryDataExpDate.get(i);					//賞味期限
				Rt[RowCount][ColActualDate] 	= AddInventoryDataActualDate.get(i);				//入荷日
				Rt[RowCount][ColBefoureQty] 	= 0;												//調整前在庫
				Rt[RowCount][ColAfterQty] 		= 0;												//調整後在庫
				Rt[RowCount][ColMsg] 			= AddInventoryDataMsg.get(i);						//調整コメント
				Rt[RowCount][ColWhCd] 			= AddInventoryDataWhCd.get(i);						//倉庫コード
				Rt[RowCount][ColClCd] 			= AddInventoryDataClCd.get(i);						//荷主コード
				Rt[RowCount][ColAdjustQty]	= 0;												//棚卸調整数
				Rt[RowCount][ColShipPlanQty]	= 0;												//引当済総数
				RowCount = RowCount+1;
			}
			
			for(int i=0;i<InventoryData.length;i++) {
				int InventoryQty	= (int)InventoryData[i][ColInventoryDataAfterQty];
				if(-1!=HitRow[i][0]) {
					Rt[HitRow[i][0]][ColAfterQty] 		= (int)Rt[HitRow[i][0]][ColAfterQty]+InventoryQty;		//調整後在庫
				}else if(-1!=HitRow[i][1]) {
					Rt[HitRow[i][1]][ColAfterQty] 		= (int)Rt[HitRow[i][1]][ColAfterQty]+InventoryQty;		//調整後在庫
				}
			}
			//調整数を計算
			for(int i=0;i<Rt.length;i++) {
				int StockQty		= (int)Rt[i][ColBefoureQty];
				int InventoryQty	= (int)Rt[i][ColAfterQty];
				int AdjustQty = InventoryQty-StockQty;
				Rt[i][ColAdjustQty]	= AdjustQty;
			}
		}else {
			ErrView(ErrMsg);
		}
		return Rt;
	}
	private static void MsEntryDefaultSet(Object[] MsEntrySet) {
		((JTextField)MsEntrySet[ColMsEntryLoc]).setText("");
		((JTextField)MsEntrySet[ColMsEntryLocName]).setText("");
		((JTextField)MsEntrySet[ColMsEntryItemCd]).setText("");
		((JTextField)MsEntrySet[ColMsEntryItemName]).setText("");
		((JTextField)MsEntrySet[ColMsEntryLot]).setText("");
		((JFormattedTextField)MsEntrySet[ColMsEntryExpDate]).setText(B100_DefaultVariable.DefaultExpDate);
		((JFormattedTextField)MsEntrySet[ColMsEntryActualDate]).setText(B100_DefaultVariable.DefaultActualDate);
		((JFormattedTextField)MsEntrySet[ColMsEntryBefoureQty]).setText("0");
		((JFormattedTextField)MsEntrySet[ColMsEntryAfterQty]).setText("0");
		((JFormattedTextField)MsEntrySet[ColMsEntryAdjustQty]).setText("0");
		((JTextField)MsEntrySet[ColMsEntryMsg]).setText("");
		
		((JTextField)MsEntrySet[ColMsEntryLoc]).setEnabled(true);
		((JTextField)MsEntrySet[ColMsEntryLocName]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryItemCd]).setEnabled(true);
		((JTextField)MsEntrySet[ColMsEntryItemName]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryLot]).setEnabled(true);
		((JFormattedTextField)MsEntrySet[ColMsEntryExpDate]).setEnabled(true);
		((JFormattedTextField)MsEntrySet[ColMsEntryActualDate]).setEnabled(true);
		((JFormattedTextField)MsEntrySet[ColMsEntryBefoureQty]).setEnabled(false);
		((JFormattedTextField)MsEntrySet[ColMsEntryAfterQty]).setEnabled(true);
		((JFormattedTextField)MsEntrySet[ColMsEntryAdjustQty]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryMsg]).setEnabled(true);
		
		if(B100_DefaultVariable.ActualDateUnControl) {
			((JFormattedTextField)MsEntrySet[ColMsEntryActualDate]).setEnabled(false);
		}
	}
	
	private static void MsEntryDataSet(Object[] MsEntrySet,
		String GetLoc,
		String GetLocName,
		String GetItemCd,
		String GetItemName,
		String GetLot,
		String GetExpDate,
		String GetActualDate,
		int GetBefoureQty,
		int GetAfterQty,
		int GetAdjustQty,
		String GetMsg,
		String GetWhCd,
		String GetClCd
		) {
		((JTextField)MsEntrySet[ColMsEntryLoc]).setText(GetLoc);
		((JTextField)MsEntrySet[ColMsEntryLocName]).setText(GetLocName);
		((JTextField)MsEntrySet[ColMsEntryItemCd]).setText(GetItemCd);
		((JTextField)MsEntrySet[ColMsEntryItemName]).setText(GetItemName);
		((JTextField)MsEntrySet[ColMsEntryLot]).setText(GetLot);
		((JFormattedTextField)MsEntrySet[ColMsEntryExpDate]).setText(GetExpDate);
		((JFormattedTextField)MsEntrySet[ColMsEntryActualDate]).setText(GetActualDate);
		((JFormattedTextField)MsEntrySet[ColMsEntryBefoureQty]).setText(""+GetBefoureQty);
		((JFormattedTextField)MsEntrySet[ColMsEntryAfterQty]).setText(""+GetAfterQty);
		((JFormattedTextField)MsEntrySet[ColMsEntryAdjustQty]).setText(""+GetAdjustQty);
		((JTextField)MsEntrySet[ColMsEntryMsg]).setText("");
		
		((JTextField)MsEntrySet[ColMsEntryLoc]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryLocName]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryItemCd]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryItemName]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryLot]).setEnabled(false);
		((JFormattedTextField)MsEntrySet[ColMsEntryExpDate]).setEnabled(false);
		((JFormattedTextField)MsEntrySet[ColMsEntryActualDate]).setEnabled(false);
		((JFormattedTextField)MsEntrySet[ColMsEntryBefoureQty]).setEnabled(false);
		((JFormattedTextField)MsEntrySet[ColMsEntryAfterQty]).setEnabled(true);
		((JFormattedTextField)MsEntrySet[ColMsEntryAdjustQty]).setEnabled(false);
		((JTextField)MsEntrySet[ColMsEntryMsg]).setEnabled(true);
	}
	
	private static Object[][] LocationMstRt(String TgtWhCd,String TgtClCd,String TgtLoc){
		ArrayList<String> SearchClCd 	= new ArrayList<String>();	//荷主コード
		ArrayList<String> SearchWhCd 	= new ArrayList<String>();	//倉庫コード
		ArrayList<String> SearchLoc 	= new ArrayList<String>();	//ロケーション
		ArrayList<String> SearchLocName = new ArrayList<String>();	//ロケーション名
		ArrayList<Integer> SearchType 	= new ArrayList<Integer>();	//ロケタイプ
		boolean LocExactMatch = false;	//ロケーション完全一致
		boolean AllSearch = false;
		
		SearchWhCd.add(TgtWhCd);
		SearchClCd.add(TgtClCd);
		SearchLoc.add(TgtLoc);
		
		Object[][] LocationMstRt = M100_LocationMstRt.LocationMstRt(
				SearchClCd,		//荷主コード
				SearchWhCd,		//倉庫コード
				SearchLoc,		//ロケーション
				SearchLocName,	//ロケーション名
				SearchType,		//ロケタイプ
				LocExactMatch,	//ロケーション完全一致
				AllSearch);
		
		return LocationMstRt;
	}
	
	private static Object[][] ItemMstRt(String TgtClCd,ArrayList<String> SearchTgtItemCd){
		ArrayList<String> SearchClCd				= new ArrayList<String>();	//荷主コード
		ArrayList<String> SearchClGpCd 				= new ArrayList<String>();	//荷主グループコード
		ArrayList<String> SearchItemCd 				= SearchTgtItemCd;	//商品コード
		ArrayList<String> SearchClItemCd 			= new ArrayList<String>();	//荷主商品コード
		ArrayList<String> SearchItemName 			= new ArrayList<String>();	//商品名
		ArrayList<String> SearchDeliveryTypeCd01 	= new ArrayList<String>();	//運送タイプコード01
		ArrayList<String> SearchDeliveryTypeCd02 	= new ArrayList<String>();	//運送タイプコード02
		ArrayList<String> SearchDeliveryTypeCd03 	= new ArrayList<String>();	//運送タイプコード03
		ArrayList<String> SearchDeliveryTypeCd04 	= new ArrayList<String>();	//運送タイプコード04
		ArrayList<String> SearchDeliveryTypeCd05 	= new ArrayList<String>();	//運送タイプコード05
		ArrayList<String> SearchItemMDNo 			= new ArrayList<String>();	//商品モデル番号（型番）
		ArrayList<String> SearchCategoryCd 			= new ArrayList<String>();	//商品カテゴリCD
		ArrayList<String> SearchCategoryName 		= new ArrayList<String>();	//商品カテゴリ名
		ArrayList<String> SearchItemColorCd 		= new ArrayList<String>();	//商品カラーコード
		ArrayList<String> SearchItemColorName 		= new ArrayList<String>();	//商品カラー名
		ArrayList<String> SearchItemSizeCd 			= new ArrayList<String>();	//商品サイズコード
		ArrayList<String> SearchItemSizeName 		= new ArrayList<String>();	//商品サイズ名
		ArrayList<String> SearchJanCd 				= new ArrayList<String>();	//JANCD
		ArrayList<String> SearchTildFG 				= new ArrayList<String>();	//温度区分
		ArrayList<String> SearchTildName 			= new ArrayList<String>();	//温度区分名
		ArrayList<String> SearchDelFg 				= new ArrayList<String>();	//削除フラグ
		boolean AllSearch = false;
		
		SearchClCd.add(TgtClCd);
		
		Object[][] ItemMstRt = M100_ItemMstRt.ItemMstRt(
				SearchClCd,				//荷主コード
				SearchClGpCd,			//荷主グループコード
				SearchItemCd,			//商品コード
				SearchClItemCd,			//荷主商品コード
				SearchItemName,			//商品名
				SearchDeliveryTypeCd01,	//運送タイプコード01
				SearchDeliveryTypeCd02,	//運送タイプコード02
				SearchDeliveryTypeCd03,	//運送タイプコード03
				SearchDeliveryTypeCd04,	//運送タイプコード04
				SearchDeliveryTypeCd05,	//運送タイプコード05
				SearchItemMDNo,			//商品モデル番号（型番）
				SearchCategoryCd,		//商品カテゴリCD
				SearchCategoryName,		//商品カテゴリ名
				SearchItemColorCd,		//商品カラーコード
				SearchItemColorName,	//商品カラー名
				SearchItemSizeCd,		//商品サイズコード
				SearchItemSizeName,		//商品サイズ名
				SearchJanCd,			//JANCD
				SearchTildFG,			//温度区分
				SearchTildName,			//温度区分名
				SearchDelFg,			//削除フラグ
				AllSearch);
		
		return ItemMstRt;
	}
	
	private static Object[][] StockRt(String TgtWhCd,String TgtClCd,String TgtLoc){
		if(null==TgtWhCd||"".equals(TgtWhCd	)) {TgtWhCd	= A00000_Main.ClWh;}
		if(null==TgtClCd||"".equals(TgtClCd	)) {TgtClCd	= A00000_Main.ClCd;}
		if(null==TgtLoc	||"".equals(TgtLoc	)) {TgtLoc	= "";}
		
		ArrayList<String> SearchClCd				= new ArrayList<String>();			//荷主コード
		ArrayList<String> SearchWhCd				= new ArrayList<String>();			//倉庫コード
		ArrayList<String> SearchClGpCD				= new ArrayList<String>();			//荷主グループCD
		ArrayList<String> SearchLoc					= new ArrayList<String>();			//ロケーション
		ArrayList<Integer>SearchType				= new ArrayList<Integer>();			//ロケタイプ　0:通常　1:保管　8:入荷時　9:引当禁止
		ArrayList<String> SearchItemCd				= new ArrayList<String>();			//商品コード
		ArrayList<String> SearchLot					= new ArrayList<String>();			//ロット
		ArrayList<String> SearchExpdateMin			= new ArrayList<String>();			//消費期限最小
		ArrayList<String> SearchExpdateMax			= new ArrayList<String>();			//消費期限最大
		ArrayList<String> SearchActualDateMin		= new ArrayList<String>();			//入荷実績日最小
		ArrayList<String> SearchActualDateMax		= new ArrayList<String>();			//入荷実績日最大
		ArrayList<Integer> SearchQtyMin				= new ArrayList<Integer>();			//数量最小
		ArrayList<Integer> SearchQtyMax				= new ArrayList<Integer>();			//数量最大
		ArrayList<Integer> SearchShipPlanQtyMin		= new ArrayList<Integer>();			//引当済数最小
		ArrayList<Integer> SearchShipPlanQtyMax		= new ArrayList<Integer>();			//引当済数最大
		ArrayList<Integer> SearchPossibleQtyMin		= new ArrayList<Integer>();			//出荷可能数最小
		ArrayList<Integer> SearchPossibleQtyMax		= new ArrayList<Integer>();			//出荷可能数最大
		ArrayList<String> SearchItemName			= new ArrayList<String>();			//商品名
		ArrayList<String> SearchClItemCd			= new ArrayList<String>();			//荷主商品コード
		ArrayList<String> SearchJanCd				= new ArrayList<String>();			//ソースマーク_BCD（バラ）
		ArrayList<String> SearchItemMdNo			= new ArrayList<String>();			//商品型番
		boolean LocExactMatch = false;													//ロケーション完全一致
		boolean AllSearch = false;														//全件検索
		boolean SortItemcdMode = false;													//商品CDでソート
		
		SearchWhCd.add(TgtWhCd);
		SearchClCd.add(TgtClCd);
		SearchLoc.add(TgtLoc);
		
		Object[][] StockRt= T100_StockRt.StockRt(
								SearchClCd,				//荷主コード
								SearchWhCd,				//倉庫コード
								SearchClGpCD,			//荷主グループCD
								SearchLoc,				//ロケーション
								SearchType,				//ロケタイプ　0:通常　1:保管　8:入荷時　9:引当禁止
								SearchItemCd,			//商品コード
								SearchLot,				//ロット
								SearchExpdateMin,		//消費期限最小
								SearchExpdateMax,		//消費期限最大
								SearchActualDateMin,	//入荷実績日最小
								SearchActualDateMax,	//入荷実績日最大
								SearchQtyMin,			//数量最小
								SearchQtyMax,			//数量最大
								SearchShipPlanQtyMin,	//引当済数最小
								SearchShipPlanQtyMax,	//引当済数最大
								SearchPossibleQtyMin,	//出荷可能数最小
								SearchPossibleQtyMax,	//出荷可能数最大
								SearchItemName,			//商品名
								SearchClItemCd,			//荷主商品コード
								SearchJanCd,			//ソースマーク_BCD（バラ）
								SearchItemMdNo,			//商品型番
								LocExactMatch,			//ロケーション完全一致
								AllSearch,
								SortItemcdMode);
		
		return StockRt;
	}
	
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\StockControl";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\StockControl\\StockInventory";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\StockControl\\StockInventory\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\StockControl\\StockInventory\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\StockControl\\StockInventory\\Err";
		
		String ErrFP = FLD_PATH+"\\ERR"+NowDTM+".txt";
		
		B100_TextExport.txt_exp2(ErrMsg, ErrFP,"UTF-8");
		
		//古いエラーデータ削除
		B100_FolderCheck.ToolsOldFileDeleteWhereFileName(FLD_PATH ,"ERR",B100_DefaultVariable.ErrTxtDelete);
		
		//ファイル開く
		File file = new File(ErrFP);
		Desktop desktop = Desktop.getDesktop();
		try {
			desktop.open(file);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
}