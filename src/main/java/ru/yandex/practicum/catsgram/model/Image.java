package ru.yandex.practicum.catsgram.model;

import lombok.EqualsAndHashCode;

import java.util.Objects;

@EqualsAndHashCode(of = { "id" })
public class Image {
    private Long id;
    private long postId;
    private String originalFileName;
    private String filePath;

    public Image(){};

    public Image(Long id, long postId, String originalFileName, String filePath) {
        this.id = id;
        this.postId = postId;
        this.originalFileName = originalFileName;
        this.filePath = filePath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public long getPostId() {
        return postId;
    }

    public void setPostId(long postId) {
        this.postId = postId;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Image image = (Image) o;
        return postId == image.postId && Objects.equals(id, image.id) && Objects.equals(originalFileName, image.originalFileName) && Objects.equals(filePath, image.filePath);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, postId, originalFileName, filePath);
    }

    @Override
    public String toString() {
        return "Image{" +
                "id=" + id +
                ", postId=" + postId +
                ", originalFileName='" + originalFileName + '\'' +
                ", filePath='" + filePath + '\'' +
                '}';
    }
}
