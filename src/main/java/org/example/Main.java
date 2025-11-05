package org.example;

import org.example.pojo.*;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class DMLJavamysql extends Mysql{

    private static PreparedStatement pstmt;

    DMLJavamysql() throws SQLException {
    }

    static Boolean checkID(Account in) throws SQLException {
        Boolean res = false;
        String sql = "select count(*) as cnt from login where username = ?";
        pstmt = getConn().prepareStatement(sql);
        pstmt.setString(1, in.getAccountid());

        ResultSet resu = pstmt.executeQuery();
        if(resu.next()) {
            res = resu.getInt("cnt") > 0;
        }
        return res;
    }

    static Boolean checkPw(Account in) throws SQLException {
        Boolean res = false;
        String sql = "select count(*) as cnt from login where password = ?";
        pstmt = getConn().prepareStatement(sql);
        pstmt.setString(1, in.getPassword());

        ResultSet resu = pstmt.executeQuery();
        if(resu.next()) {
            res = resu.getInt("cnt") > 0;
        }
        return res;
    }

    static Boolean insertINFO(Account in) throws SQLException {
        String sql = "insert into login (username, password) values (?, ?)";
        pstmt = getConn().prepareStatement(sql);

        pstmt.setString(1,in.getAccountid());
        pstmt.setString(2,in.getPassword());

        int cnt = pstmt.executeUpdate();

        if(cnt!=0) return true;
        else return false;
    }

    static Integer updatePassword(Account ori, Account cur) throws SQLException {
        Integer res = 0;
        String sql = "select count(*) as cnt from login where username = ? and password = ?";
        pstmt = getConn().prepareStatement(sql);
        pstmt.setString(1,ori.getAccountid());
        pstmt.setString(2,ori.getPassword());

        ResultSet resu = pstmt.executeQuery();
        if(resu.next() && resu.getInt("cnt") > 0){
            String usql = "update login set password = ? where username = ?";
            pstmt = getConn().prepareStatement(usql);
            pstmt.setString(1,cur.getPassword());
            pstmt.setString(2, ori.getAccountid());
            int flag = pstmt.executeUpdate();
            if(flag != 0) res = 1; else res = 0;
        } else {
            res = -1;
        }
        return res;
    }

    static Boolean checkINFO(Account user) throws SQLException {
        Boolean res = false;
        String sql = "select count(*) as cnt from login where username = ? and password = ?";
        pstmt = getConn().prepareStatement(sql);
        pstmt.setString(1, user.getAccountid());
        pstmt.setString(2, user.getPassword());
        ResultSet resu = pstmt.executeQuery();
        if(resu.next()) {
            res = resu.getInt("cnt") > 0;
        }
        return res;
    }

    static boolean insertSettingData(SettingData in) throws SQLException {
        String sql = "insert into setting (username, gaojinrate, rate, initF) values (?, ?, ?, ?)";
        pstmt = getConn().prepareStatement(sql);

        pstmt.setString(1,in.getUsername());
        pstmt.setDouble(2,in.getGaojinRate());
        pstmt.setDouble(3,in.getRate());
        pstmt.setDouble(4, in.getInitF());

        int cnt = pstmt.executeUpdate();

        if(cnt!=0) return true;
        else return false;
    }

    static SettingData getSettingData(GameData in) throws SQLException {
        String username = in.getUsername();
        SettingData res = new SettingData();
        res.setUsername(username);
        getConn().setAutoCommit(false);
        try {
            getConn().commit();
            String sql = "select gaojinrate,rate,initF from setting where username = ?";
            pstmt = getConn().prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet resu = pstmt.executeQuery();
            int count = 0;
            while(resu.next())
            {
                res.setRate(resu.getDouble("rate"));
                res.setGaojinRate(resu.getDouble("gaojinrate"));
                res.setInitF(resu.getDouble("initF"));
                count++;
            }
            if(count == 0) {
                res = new SettingData(username,0.4,0.05,10000.00);
                assert(insertSettingData(res));
            }
        }
        catch(Exception e){
            getConn().rollback();
        }
        return res;
    }

    static boolean insertAssetData(AssetData in) throws SQLException {
        String sql = "insert into asset (username, university, house, car, finalTar, firms, debuff, organization) values (?, ?, ?, ?, ?, ?, ?, ?)";
        pstmt = getConn().prepareStatement(sql);

        pstmt.setString(1,in.getUsername());
        pstmt.setBoolean(2,in.getUniversity());
        pstmt.setBoolean(3,in.getHouse());
        pstmt.setBoolean(4, in.getCar());
        pstmt.setBoolean(5,in.getFinalTar());
        pstmt.setBoolean(6,in.getFirms());
        pstmt.setBoolean(7, in.getDebuff());
        pstmt.setBoolean(8,in.getOrganization());

        int cnt = pstmt.executeUpdate();

        if(cnt!=0) return true;
        else return false;
    }

    static AssetData getAssetData(GameData in) throws SQLException {
        String username = in.getUsername();
        AssetData res = new AssetData();
        res.setUsername(username);

        getConn().setAutoCommit(false);
        try {
            getConn().commit();
            String sql = "select university,house,car,finalTar,firms,debuff,organization from asset where username = ?";
            pstmt = getConn().prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet resu = pstmt.executeQuery();
            int count = 0;
            while(resu.next())
            {
                res.setUniversity(resu.getBoolean("university"));
                res.setHouse(resu.getBoolean("house"));
                res.setCar(resu.getBoolean("car"));
                res.setFinalTar(resu.getBoolean("finalTar"));
                res.setDebuff(resu.getBoolean("debuff"));
                res.setFirms(resu.getBoolean("firms"));
                res.setOrganization(resu.getBoolean("organization"));
                count++;
            }
            if(count == 0) {
                res = new AssetData(username,false,false,false,false,false,false,false);
                assert(insertAssetData(res));
            }
        }
        catch(Exception e){
            getConn().rollback();
        }
        return res;
    }

    static boolean insertSourceData(SourceData in) throws SQLException {
        String sql = "insert into source (username, frombank, fromstock, fromself, fromasset, fromaomen) values (?, ?, ?, ?, ?, ?)";
        pstmt = getConn().prepareStatement(sql);

        pstmt.setString(1,in.getUsername());
        pstmt.setDouble(2,in.getFromBank());
        pstmt.setDouble(3,in.getFromStock());
        pstmt.setDouble(4, in.getFromSelf());
        pstmt.setDouble(5,in.getFromAsset());
        pstmt.setDouble(6,in.getFromAomen());

        int cnt = pstmt.executeUpdate();

        if(cnt!=0) return true;
        else return false;
    }

    static SourceData getSourceData(GameData in) throws SQLException {
        String username = in.getUsername();
        SourceData res = new SourceData();
        res.setUsername(username);

        getConn().setAutoCommit(false);
        try {
            getConn().commit();
            String sql = "select frombank,fromstock,fromself,fromasset,fromaomen from source where username = ?";
            pstmt = getConn().prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet resu = pstmt.executeQuery();
            int count = 0;
            while(resu.next())
            {
                res.setFromBank(resu.getDouble("frombank"));
                res.setFromStock(resu.getDouble("fromstock"));
                res.setFromSelf(resu.getDouble("fromself"));
                res.setFromAsset(resu.getDouble("fromasset"));
                res.setFromAomen(resu.getDouble("fromaomen"));
                count++;
            }
            if(count == 0) {
                res = new SourceData(username,0.00,0.00,0.00,0.00,0.00);
                assert(insertSourceData(res));
            }
        }
        catch(Exception e){
            getConn().rollback();
        }
        return res;
    }

    static boolean insertGameData(String username, double balance,double remain) throws SQLException {
        String sql = "insert gamedata values (?, ?, ?)";
        pstmt = getConn().prepareStatement(sql);

        pstmt.setString(1,username);
        pstmt.setDouble(2,balance);
        pstmt.setDouble(3,remain);

        int cnt = pstmt.executeUpdate();

        if(cnt!=0) return true;
        else return false;
    }

    static GameData getGamedata(String username) throws SQLException {
        GameData res= new GameData();
        res.setUsername(username);
        getConn().setAutoCommit(false);
        try {
            getConn().commit();
            String sql = "select balance,remain from gamedata where username = ?";
            pstmt = getConn().prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet resu = pstmt.executeQuery();
            int count = 0;
            while(resu.next())
            {
                res.setBalance(resu.getDouble("balance"));
                res.setRemainBank(resu.getDouble("remain"));
                count++;
            }
            if(count == 0) {
                res = new GameData(username,0.00,0.00,getAssetData(res),getSourceData(res),getSettingData(res));
                assert(insertGameData(username,0.00,0.00));
            }
        }
        catch(Exception e){
            getConn().rollback();
        }
        return res;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
//        Mysql.initTable();

    }
}