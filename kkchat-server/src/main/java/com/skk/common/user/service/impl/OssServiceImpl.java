package com.skk.common.user.service.impl;


import com.skk.common.common.utils.AssertUtil;
import com.skk.common.user.domain.enums.OssSceneEnum;
import com.skk.common.user.domain.vo.req.UploadUrlReq;
import com.skk.common.user.service.OssService;
import com.skk.oss.MinIOTemplate;
import com.skk.oss.domain.OssReq;
import com.skk.oss.domain.OssResp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Description:
 */
@Service
public class OssServiceImpl implements OssService {
    @Autowired
    private MinIOTemplate minIOTemplate;

    @Override
    public OssResp getUploadUrl(Long uid, UploadUrlReq req) {
        OssSceneEnum sceneEnum = OssSceneEnum.of(req.getScene());
        AssertUtil.isNotEmpty(sceneEnum, "场景有误");
        OssReq ossReq = OssReq.builder()
                .fileName(req.getFileName())
                .filePath(sceneEnum.getPath())
                .uid(uid)
                .build();
        return minIOTemplate.getPreSignedObjectUrl(ossReq);
    }
}
